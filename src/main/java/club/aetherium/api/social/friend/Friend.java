package club.aetherium.api.social.friend;

import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Getter @Setter
public class Friend {
    private final Long aetheriumId;
    private final String name;
    private boolean online;

    public Friend(Long aetheriumId, String name) {
        this.aetheriumId = aetheriumId;
        this.name = name;
    }
}