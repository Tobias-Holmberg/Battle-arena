package actions;

public enum ActionType {
    ATTACK(true),
    DEFENCE(false),
    HEAL(false),
    MANA(false);

    private final boolean requiresTarget;

    ActionType(boolean requiresTarget) {
        this.requiresTarget = requiresTarget;
    }

    public boolean isRequiresTarget() {
        return requiresTarget;
    }
}
