package net.alexthedolphin0.hexsable.actions.sublevel

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.DoubleIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import dev.ryanhcode.sable.sublevel.ServerSubLevel
import net.alexthedolphin0.hexsable.actions.getSubLevel

class OpSubLevelMass : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val s = args.getSubLevel(env.world, 0, argc) ?: return listOf(NullIota.INSTANCE)
        //TODO(Implement sublevel range assertion; make sure to use bounds of sublevel instead of center)
        s as ServerSubLevel
        return listOf(DoubleIota(s.massTracker.mass))
    }
}