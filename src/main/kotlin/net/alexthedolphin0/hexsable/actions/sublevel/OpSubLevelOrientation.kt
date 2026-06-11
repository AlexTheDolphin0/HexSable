package net.alexthedolphin0.hexsable.actions.sublevel

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import net.alexthedolphin0.hexsable.actions.getSubLevel
import net.alexthedolphin0.hexsable.iota.QuaternionIota

class OpSubLevelOrientation() : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val s = args.getSubLevel(env.world, 0, argc) ?: return listOf(NullIota.INSTANCE)
        //TODO(Implement sublevel range assertion; make sure to use bounds of sublevel instead of center)
        return listOf(QuaternionIota(s.logicalPose().orientation()))
    }
}