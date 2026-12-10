package edu.luc.cs.laufer.cs371.miniool

import scala.language.postfixOps

/** Checks interpretation of conditional statements. */
class TestIfStatement extends munit.FunSuite:

  val store = Map[String, Cell](
    "x" -> Cell(2),
    "y" -> Cell(3),
    "r" -> Cell(0)
  )

  val s =
    Sequence(
      Assignment(Variable("x"), If(Plus(Variable("y"), Constant(3)), Constant(7), Constant(8))),
      Assignment(Variable("y"), If(Variable("r"), Constant(5), Constant(6)))
    )

  test("IfStatement".tag(ExpectedFail)):
    Execute(store)(s): Unit
    assert(store - "x" - "y" - "r" isEmpty)
    assert(store("x").get.left.toOption.get == 7)
    assert(store("y").get.left.toOption.get == 6)
    assert(store("r").get.left.toOption.get == 0)

end TestIfStatement
