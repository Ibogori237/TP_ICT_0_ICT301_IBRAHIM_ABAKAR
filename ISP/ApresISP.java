package ISP;

interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class Robot implements Workable {
    public void work() {}
}

class Human implements Workable, Eatable {
    public void work() {}
    public void eat() {}
}
