package org.example.dao;

import jakarta.persistence.*;
import org.example.entities.Task;
import org.example.dto.TaskDTO;

import java.util.List;
import java.util.stream.Collectors;

public class TaskDAO {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("taskPU");

    public TaskDTO create(String title, String description) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Task task = new Task(title, description);
            em.persist(task);

            em.getTransaction().commit();

            return convertToDTO(task);

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public TaskDTO read(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            Task task = em.find(Task.class, id);
            if (task != null) {
                return convertToDTO(task);
            }
            return null;
        } finally {
            em.close();
        }
    }

    public TaskDTO update(Long id, String title, String description) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Task task = em.find(Task.class, id);
            if (task == null) {
                return null;
            }

            task.setTitle(title);
            task.setDescription(description);

            em.getTransaction().commit();

            return convertToDTO(task);

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }


    public boolean delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Task task = em.find(Task.class, id);
            if (task != null) {
                em.remove(task);
                em.getTransaction().commit();
                return true;
            }

            return false;

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<TaskDTO> getAll() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Task> tasks =
                    em.createQuery("SELECT t FROM Task t", Task.class)
                            .getResultList();

            return tasks.stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());

        } finally {
            em.close();
        }
    }

    private TaskDTO convertToDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription()
        );
    }
}