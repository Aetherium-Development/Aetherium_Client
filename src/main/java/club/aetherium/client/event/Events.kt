package club.aetherium.client.event

import net.minecraft.entity.Entity
import net.minecraft.util.IChatComponent

open class Event {
    var cancelled = false
}
class EventUpdate : Event()
class EventTick : Event()
class EventRender2D(val nvg:Boolean) : Event()
class EventAttack(val target: Entity) : Event()
class EventDamage(val target: Entity) : Event()
class EventChat(val message: IChatComponent) : Event()
