package net.alexthedolphin0.hexsable.actions.quaternion

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getDouble
import at.petrak.hexcasting.api.casting.iota.DoubleIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import net.alexthedolphin0.hexsable.actions.getQuaternion
import net.alexthedolphin0.hexsable.iota.QuaternionIota
import net.minecraft.world.phys.Vec3
import org.joml.AxisAngle4d
import org.joml.Quaterniond
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.times

class OpDoubleQuaternion() : ConstMediaAction {
    override val argc = 4
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val w = args.getDouble(0,argc)
        val x = args.getDouble(1,argc)
        val y = args.getDouble(2,argc)
        val z = args.getDouble(3,argc)
        return listOf(QuaternionIota(w,x,y,z))
    }
}