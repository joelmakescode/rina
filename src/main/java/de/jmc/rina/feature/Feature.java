package de.jmc.rina.feature;

public interface Feature {
    void enable();

    default void disable() {}
}
