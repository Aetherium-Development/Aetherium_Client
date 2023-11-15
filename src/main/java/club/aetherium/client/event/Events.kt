package club.aetherium.client.event

open class Event {
    var cancelled = false
}
class EventUpdate : Event()
class EventRender2D(val nvg:Boolean) : Event()