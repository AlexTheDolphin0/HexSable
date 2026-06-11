package net.alexthedolphin0.hexsable.actions.quaternion

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getVec3
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import dev.ryanhcode.sable.companion.math.JOMLConversion
import net.alexthedolphin0.hexsable.actions.getQuaternion
import net.minecraft.world.phys.Vec3
import org.joml.AxisAngle4d
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.times
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.toVec3

class OpRotateByQuaternion: ConstMediaAction {
    override val argc = 2
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val quaternion = args.getQuaternion(1, argc)
        val vec = JOMLConversion.toJOML(args.getVec3(0, argc))
        return listOf(
            Vec3Iota(vec.rotate(quaternion).toVec3())
        )
    }
}