package ua.university;

public enum OrderState {
    NEW, PAID, SHIPPED, DELIVERED, STOPPED
}
// Переходи станів: NEW -> PAID -> SHIPPED -> DELIVERED, скасування тільки з NEW.