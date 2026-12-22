// still breaks LSP (Himansa's part)
public class Visitor extends Member {

    public Visitor(String name, String email) {
        super(name, new VisitorPolicy(), email, "");
    }

    @Override
    public void borrow(String title) {
        throw new UnsupportedOperationException("Visitors can not borrow books!");
    }
}
