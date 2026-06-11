package net.alexthedolphin0.hexsable.arithmetic.quaternion

import at.petrak.hexcasting.api.casting.arithmetic.Arithmetic
import at.petrak.hexcasting.api.casting.arithmetic.engine.InvalidOperatorException
import at.petrak.hexcasting.api.casting.arithmetic.operator.Operator
import at.petrak.hexcasting.api.casting.math.HexPattern

class QuaternionArithmetic : Arithmetic {
    val OPS : List<HexPattern> = listOf(
        Arithmetic.MUL
    )
    override fun arithName(): String {
        return "quaternion_maths"
    }

    override fun opTypes(): Iterable<HexPattern?> {
        return OPS;
    }

    override fun getOperator(p0: HexPattern?): Operator {
        if (p0 == Arithmetic.MUL) {
            return OperatorQuaternionMul()
        }
        throw InvalidOperatorException(p0.toString() + "is not a valid operator in Arithmetic " + this)
    }

}