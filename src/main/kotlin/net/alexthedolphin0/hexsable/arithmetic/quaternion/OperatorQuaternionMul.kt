package net.alexthedolphin0.hexsable.arithmetic.quaternion

import at.petrak.hexcasting.api.casting.arithmetic.operator.OperatorBasic
import at.petrak.hexcasting.api.casting.arithmetic.predicates.IotaMultiPredicate
import at.petrak.hexcasting.api.casting.arithmetic.predicates.IotaPredicate
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import net.alexthedolphin0.hexsable.iota.QuaternionIota
import net.minecraft.network.chat.Component
import org.joml.Quaterniond

class OperatorQuaternionMul : OperatorBasic(2, IotaMultiPredicate.all(IotaPredicate.ofType(QuaternionIota.TYPE))) {
    override fun apply(
        iotas: Iterable<Iota>,
        env: CastingEnvironment
    ): Iterable<Iota> {
        val it = iotas.iterator().withIndex()
        val q0 = it.next().value
        val q1 = it.next().value

        if (q0 !is QuaternionIota)
            throw MishapInvalidIota(q0, 0, Component.literal("quaternion"))
        if (q1 !is QuaternionIota)
            throw MishapInvalidIota(q1, 1, Component.literal("quaternion"))
        val result : Quaterniond = Quaterniond(0.0,0.0,0.0,0.0)
        return listOf(QuaternionIota(q0.quaternion.mul(q1.quaternion, result)))
    }
}