package funcionais;


public class RunnableExercicio {
    public static void main(String[] args) {
        Runnable tarefa1 = () -> System.out.println("executando tarefa");
        Runnable tarefa2 = () -> System.out.println("executando segunda tarefa");

        tarefa1.run();
        tarefa2.run();
    }
}