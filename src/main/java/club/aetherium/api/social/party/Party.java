package club.aetherium.api.social.party;

import lombok.Getter;

import java.util.HashSet;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Getter
public class Party {
    private final HashSet<String> partyMembers = new HashSet<>();

    public void addMember(String member) {
        partyMembers.add(member);
    }

    public void kickMember(String member) {
        partyMembers.remove(member);
    }

    public boolean isMember(String member) {
        return partyMembers.contains(member);
    }

    public int size() {
        return partyMembers.size();
    }
}