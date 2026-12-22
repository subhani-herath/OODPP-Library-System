// LSP fixed: Visitor no longer overrides borrow() to throw an exception.
// It can be used anywhere a Member is used.
public class Visitor extends Member {

    public Visitor(String name, String email) {
        super(name, new VisitorPolicy(), email, "");
    }
}
