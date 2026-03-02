package org.example;

import org.example.dao.TaskDAO;
import org.example.dto.TaskDTO;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        TaskDAO dao = new TaskDAO();

        TaskDTO t1 = dao.create("Learn Hibernate", "Complete full tutorial");
        System.out.println(t1);

        TaskDTO t2 = dao.create("Learn JPA", "Complete Course");
        System.out.println(t2);

        TaskDTO read = dao.read(t1.getId());
        System.out.println("Read: " + read);

        TaskDTO updated = dao.update(t1.getId(),
                "Learn Advanced Hibernate",
                "Understand mappings and relationships");


        System.out.println("Updated: " + updated);

//        List<TaskDTO> all = dao.getAll();
//        all.forEach(System.out::println);

//        boolean deleted = dao.delete(t1.getId());
//        System.out.println("Deleted: " + deleted);
    }
}