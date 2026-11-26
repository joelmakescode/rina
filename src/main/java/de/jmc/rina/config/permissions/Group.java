package de.jmc.rina.config.permissions;

import java.util.List;

public record Group(String name, List<String> inherits, List<String> permissions) {
}
