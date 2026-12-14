from fastapi import FastAPI, Depends
from sqlalchemy import create_engine
from dbmodel import Base, Order, Waiter, Dish, Position, Transaction
from sqlalchemy.orm import Session, sessionmaker
from datetime import datetime
from pydantic import BaseModel

db = "sqlite:///./therealmf.db"

engine = create_engine(
    db, connect_args={"check_same_thread": False}
)
SessionLocal = sessionmaker(autocommit=False, autoflush=False, bind=engine)

Base.metadata.create_all(bind=engine)

def get_db():
    db = SessionLocal() 
    try:
        yield db
    finally:
        db.close()



app = FastAPI()

class PositionCreate(BaseModel):
  dish_id: int
  count: int

@app.post("/order")
def newOrder(positions: list[PositionCreate], tableno: int, waiter: int, dbSession: Session = Depends(get_db)):

    
    order = Order(createdat=str(datetime.now()), table_no=tableno, waiter_id=waiter)
    
    dids = {p.dish_id for p in positions}
    dishes = dbSession.query(Dish).filter(Dish.id.in_(dids)).all()
    dishes_map = {d.id: d for d in dishes}


    orderTotal = 0
    dbSession.add(order)

    dbSession.flush()

    for p in positions:
        position = Position(order_id=order.id, dish_id=p.dish_id, count=p.count)
        dbSession.add(position)

        dish = dishes_map[p.dish_id]
        orderTotal += dish.price * p.count


    transaction = Transaction(createdat=str(datetime.now()), order_id=order.id, amount=orderTotal)
    dbSession.add(transaction)
    
    dbSession.commit()

@app.get("/alldishes")
def allDishes(dbSession: Session = Depends(get_db)):
    dishes = dbSession.query(Dish).all()
    return [{"id": d.id, "name": d.name, "price": d.price} for d in dishes]


@app.get("/allwaiters")
def allWaiters(dbSession: Session = Depends(get_db)):
    waiters = dbSession.query(Waiter).all()
    return [{"id": w.id, "waiter": w.name + " " + w.last_name} for w in waiters]