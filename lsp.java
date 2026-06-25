interface Bird {
    public void fly();
}

class Pegion implements Bird { //Pegion -> Bird (Obeys LSP)
    public void fly() { System.out.println("I can Fly........."); }
}

class Ostrich implements Bird { // Ostrich -> Bird (Violates LSP)
    public void fly() { throw new UnsupportedOperationException(); }
}

class lsp {
    public static void main(String[] args) {
        Pegion p = new Pegion();
        p.fly();
        Ostrich o = new Ostrich();
        o.fly();
    }
}