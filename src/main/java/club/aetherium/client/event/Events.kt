package club.aetherium.client.event

import net.minecraft.entity.Entity

open class Event {
    var cancelled = false
}
class EventUpdate : Event()
class EventRender2D(val nvg:Boolean) : Event()
class EventAttack(val target: Entity) : Event()