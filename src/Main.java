class Main{
    static void main() {
        System.out.println("Hello, World!");

        Task task = new Task(1, "Learn Git");
        System.out.println(task);
        task.markDone();
        System.out.println(task);

    }
}