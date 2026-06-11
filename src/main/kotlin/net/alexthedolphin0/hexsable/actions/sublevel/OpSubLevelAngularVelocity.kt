package net.alexthedolphin0.hexsable.actions.sublevel

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import dev.ryanhcode.sable.sublevel.ServerSubLevel
import net.alexthedolphin0.hexsable.actions.getSubLevel
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.toVec3

class OpSubLevelAngularVelocity : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val s = (args.getSubLevel(env.world, 0, argc) ?: return listOf(NullIota.INSTANCE)) as ServerSubLevel
        //TODO(Implement sublevel range assertion; make sure to use bounds of sublevel instead of center)
        return listOf(Vec3Iota(s.latestAngularVelocity.toVec3()))
    }
}