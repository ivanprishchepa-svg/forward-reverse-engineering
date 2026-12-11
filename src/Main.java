import java.util.Date;
import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Университетская информационная система ===\n");

        // 1. Создание структуры университета
        Faculty fkn = new Faculty("Факультет компьютерных наук");
        Institute softwareDept = new Institute("Кафедра ПО", "Главный корпус, ауд. 401");
        Institute aiDept = new Institute("Кафедра ИИ", "Главный корпус, ауд. 402");

        fkn.addInstitute(softwareDept);
        fkn.addInstitute(aiDept);

        // 2. Создание сотрудников
        Lecturer lecturer = new Lecturer(1001, "Петров П.П.", "petrov@vsu.ru", "Базы данных");
        ResearchAssociate researcher = new ResearchAssociate(1002, "Иванов И.И.", "ivanov@vsu.ru", "Машинное обучение");
        AdministrativeEmployee admin = new AdministrativeEmployee(1003, "Сидоров С.С.", "sidorov@vsu.ru");

        // 3. Назначение декана
        fkn.setDean(lecturer);

        // 4. Прикрепление к кафедрам
        lecturer.attachToInstitute(softwareDept);
        researcher.attachToInstitute(aiDept);
        researcher.attachToInstitute(softwareDept);

        // 5. Создание проекта и участие в нём
        Date startDate = new GregorianCalendar(2026, 0, 1).getTime();
        Date endDate = new GregorianCalendar(2026, 11, 31).getTime();
        Project aiProject = new Project("Нейросети в образовании", startDate, endDate);

        lecturer.joinProject(aiProject, 10);
        researcher.joinProject(aiProject, 20);

        // 6. Создание курса и назначение преподавателю
        Course dbCourse = new Course("Реляционные базы данных", 101, 36.5f);
        lecturer.teach(dbCourse);

        // ====== ВЫВОД РЕЗУЛЬТАТОВ ======
        System.out.println("Всего сотрудников: " + Employee.getCounter());
        System.out.println("\n--- Факультет: " + fkn.getName() + " ---");
        System.out.println("Декан: " + fkn.getDean().getName());
        System.out.println("Кафедр: " + fkn.getInstitutes().size());

        System.out.println("\n--- Преподаватель: " + lecturer.getName() + " ---");
        System.out.println("SSN: " + lecturer.getSsNo());
        System.out.println("Email: " + lecturer.getEmail());
        System.out.println("Область исследований: " + lecturer.getFieldOfStudy());
        System.out.println("Кафедры:");
        for (Institute inst : lecturer.getAttachedInstitutes()) {
            System.out.println("  - " + inst.getName() + " (" + inst.getAddress() + ")");
        }
        System.out.println("Участие в проектах:");
        for (Participation p : lecturer.getParticipations()) {
            System.out.println("  - " + p.getProject().getName() + ": " + p.getHours() + " ч.");
        }
        System.out.println("Ведёт курсы:");
        for (Course c : lecturer.getCourses()) {
            System.out.println("  - " + c.getId() + ". " + c.getName() + " (" + c.getHours() + " ч/нед)");
        }

        System.out.println("\n--- Научный сотрудник: " + researcher.getName() + " ---");
        System.out.println("Область исследований: " + researcher.getFieldOfStudy());
        System.out.println("Кафедр: " + researcher.getAttachedInstitutes().size());
        System.out.println("Участие в проектах:");
        for (Participation p : researcher.getParticipations()) {
            System.out.println("  - " + p.getProject().getName() + ": " + p.getHours() + " ч.");
        }

        System.out.println("\n--- Проект: " + aiProject.getName() + " ---");
        System.out.println("Длительность (мс): " + aiProject.getDuration());
        System.out.println("Завершён: " + aiProject.isFinished());

        System.out.println("\n--- Административный сотрудник: " + admin.getName() + " ---");
        System.out.println("Email: " + admin.getEmail());
    }
}