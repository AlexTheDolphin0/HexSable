package net.alexthedolphin0.hexsable.actions.spells

import at.petrak.hexcasting.api.casting.ParticleSpray
import at.petrak.hexcasting.api.casting.RenderedSpell
import at.petrak.hexcasting.api.casting.castables.SpellAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getVec3
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.misc.MediaConstants
import dev.ryanhcode.sable.api.physics.force.ForceGroups
import dev.ryanhcode.sable.companion.math.JOMLConversion
import dev.ryanhcode.sable.sublevel.ServerSubLevel
import dev.ryanhcode.sable.sublevel.SubLevel
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem
import net.alexthedolphin0.hexsable.HexSable
import net.alexthedolphin0.hexsable.actions.getSubLevel
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.phys.Vec3
import org.apache.logging.log4j.Level
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.minus
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.toVec3

class OpSubLevelImpulse : SpellAction {
    override val argc: Int
        get() = 3
    override fun executeWithUserdata(
        args: List<Iota>,
        env: CastingEnvironment,
        userData: CompoundTag
    ): SpellAction.Result {
        val target = args.getSubLevel(env.world, 0, argc)
        val motion = args.getVec3(1, argc)
        val impulseLocation = args.getVec3(2, argc)
        //TODO(Implement sublevel range assertion; make sure to use bounds of sublevel instead of center)
        //TODO(Implement impulse bounds within sublevel)
        env.assertVecInRange(impulseLocation)
        val motionForCost = motion.length()

        return SpellAction.Result(
            Spell(target, motion, impulseLocation),
            (motionForCost * MediaConstants.DUST_UNIT).toLong(),
            listOf(
                ParticleSpray(
                    impulseLocation,
                    motion.normalize(),
                    0.0,
                    0.1
                )
            ),
        )
    }

    override fun execute(args: List<Iota>, env: CastingEnvironment): SpellAction.Result {
        throw IllegalStateException()
    }

    private data class Spell(val target: SubLevel?, val motion: Vec3, val impulseLocation: Vec3) : RenderedSpell {
        override fun cast(env: CastingEnvironment) {
            target as ServerSubLevel
            val localImpulseLocation = target.logicalPose().transformPositionInverse(impulseLocation)
            val localMotion = target.logicalPose().transformNormalInverse(motion)
            val physicsHandle = SubLevelPhysicsSystem.get(env.world).getPhysicsHandle(target)
            physicsHandle.applyImpulseAtPoint(localImpulseLocation,localMotion)
        }
    }
}