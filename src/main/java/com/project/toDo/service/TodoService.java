package com.project.toDo.service;

import com.project.toDo.model.Todo;
import com.project.toDo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    public List<Todo> findAll(){
        return todoRepository.findAll();
    }

    public Todo findById(long Id){
        return todoRepository.findById(Id).orElseThrow(() -> new RuntimeException("To do not found with Id: " + Id));
    }

    public Todo create(Todo newtodo){
        return todoRepository.save(newtodo);
    }

    public Todo update(Long id, Todo todo) {
        Todo existing = findById(id);
        existing.setTitle(todo.getTitle());
        existing.setDescription(todo.getDescription());
        existing.setCompleted(todo.isCompleted());
        return todoRepository.save(existing);
    }

    public void delete(Long id) {
        Todo existing = findById(id);
        todoRepository.delete(existing);
    }
}
