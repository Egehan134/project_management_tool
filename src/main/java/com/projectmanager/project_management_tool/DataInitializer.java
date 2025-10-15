package com.projectmanager.project_management_tool;

import com.projectmanager.project_management_tool.model.Project;
import com.projectmanager.project_management_tool.model.Task;
import com.projectmanager.project_management_tool.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProjectRepository projectRepository;

    @Autowired
    public DataInitializer(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (projectRepository.count() == 0) {
            Project project1 = new Project();
            project1.setName("E-Ticaret Sitesi Geliştirme");
            project1.setDescription("Müşteri için yeni bir e-ticaret platformu oluşturulacak.");

            Task task1 = new Task();
            task1.setTitle("Ana sayfa tasarımı");
            task1.setStatus("Tamamlandı");
            task1.setProject(project1);

            Task task2 = new Task();
            task2.setTitle("Ürün listeleme sayfası");
            task2.setStatus("Devam Ediyor");
            task2.setProject(project1);

            project1.getTasks().add(task1);
            project1.getTasks().add(task2);

            Project project2 = new Project();
            project2.setName("Mobil Bankacılık Uygulaması");
            project2.setDescription("iOS ve Android için mobil bankacılık uygulaması.");

            Task task3 = new Task();
            task3.setTitle("Login ekranı geliştirme");
            task3.setStatus("Bekliyor");
            task3.setProject(project2);

            project2.getTasks().add(task3);

            projectRepository.save(project1);
            projectRepository.save(project2);

            System.out.println("Başlangıç verileri başarıyla oluşturuldu.");
        }
    }
}