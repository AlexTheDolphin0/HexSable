package net.alexthedolphin0.hexsable.actions.sublevel

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getVec3
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import net.alexthedolphin0.hexsable.actions.getSubLevel

class OpVec3ProjectIntoSubLevel : ConstMediaAction {
    override val argc = 2
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val v = args.getVec3(1, argc)
        val s = args.getSubLevel(env.world, 0, argc) ?: return listOf(Vec3Iota(v))
        //TODO(Implement sublevel range assertion; make sure to use bounds of sublevel instead of center)
        return listOf(Vec3Iota(s.logicalPose().transformPositionInverse(v)))
    }
}