package club.aetherium.api.social.party;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
public class PartyManager {
    private Party currentParty;

    public Party getCurrentParty() {
        return currentParty;
    }

    public Party createParty() {
        currentParty = new Party();
        return currentParty;
    }

    public void leaveParty() {
        currentParty = null;
    }

    public void joinParty(long partyId) {
        // TODO Implement Party System
    }
}