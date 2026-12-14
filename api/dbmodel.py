from typing import List
from sqlalchemy import ForeignKey, Integer, Float, String, text
from sqlalchemy.orm import DeclarativeBase, Mapped, mapped_column, relationship


class Base(DeclarativeBase):
    pass


class Dish(Base):
    __tablename__ = "Dish"

    id: Mapped[int] = mapped_column(Integer, primary_key=True, autoincrement=True)
    name: Mapped[str] = mapped_column(String, nullable=False)
    price: Mapped[float] = mapped_column(Float, nullable=False)

    # Связь с позициями в заказах
    positions: Mapped[List["Position"]] = relationship(
        back_populates="dish", cascade="all, delete-orphan"
    )


class Waiter(Base):
    __tablename__ = "Waiter"

    id: Mapped[int] = mapped_column(Integer, primary_key=True, autoincrement=True)
    name: Mapped[str] = mapped_column(String, nullable=False)
    last_name: Mapped[str] = mapped_column(String, nullable=False)

    # Связь с заказами официанта
    orders: Mapped[List["Order"]] = relationship(
        back_populates="waiter", cascade="all, delete-orphan"
    )


class Order(Base):
    __tablename__ = "Order"

    id: Mapped[int] = mapped_column(Integer, primary_key=True)
    createdat: Mapped[str] = mapped_column(String, nullable=False)
    table_no: Mapped[int] = mapped_column(Integer, nullable=False)
    waiter_id: Mapped[int] = mapped_column(
        ForeignKey("Waiter.id", ondelete="CASCADE"), nullable=False
    )

    # Связи
    waiter: Mapped["Waiter"] = relationship(back_populates="orders")
    positions: Mapped[List["Position"]] = relationship(back_populates="order")
    transactions: Mapped[List["Transaction"]] = relationship(back_populates="order")


class Position(Base):
    __tablename__ = "Position"


    order_id: Mapped[int] = mapped_column(
        ForeignKey("Order.id"), primary_key=True, nullable=False
    )
    dish_id: Mapped[int] = mapped_column(
        ForeignKey("Dish.id", ondelete="CASCADE"), primary_key=True, nullable=False
    )
    count: Mapped[int] = mapped_column(
        Integer, nullable=False, default=1, server_default=text("1")
    )

    # Связи
    order: Mapped["Order"] = relationship(back_populates="positions")
    dish: Mapped["Dish"] = relationship(back_populates="positions")


class Transaction(Base):
    __tablename__ = "Transaction"

    id: Mapped[int] = mapped_column(Integer, primary_key=True)
    createdat: Mapped[str] = mapped_column(String, nullable=False)
    order_id: Mapped[int] = mapped_column(ForeignKey("Order.id"), nullable=False)
    amount: Mapped[float] = mapped_column(Float, nullable=False)

    # Связь
    order: Mapped["Order"] = relationship(back_populates="transactions")

