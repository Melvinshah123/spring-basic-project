package com.in28minutes.springboot.myfirstwebapp.todo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@SessionAttributes("name")
public class ToDoController {
    // /list-todos

    private ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        super();
        this.toDoService = toDoService;
    }

    @RequestMapping("/list-todos")
    public String listAllTodos(ModelMap model){
        List<ToDo> todos = toDoService.findByUsername("com.in28minutes");
        model.addAttribute("todos" , todos);
        return "listTodos";
    }

    @RequestMapping(value="/add-todo" , method = RequestMethod.GET)
    public String showNewTodoPage(ModelMap model){
        String username = (String)model.get("name");
        ToDo todo = new ToDo(0 , username , "Default Desc" , LocalDate.now().plusYears(1) , false);
        model.put("todo" , todo);
        return "todo";
    }

    @RequestMapping(value="/add-todo" , method = RequestMethod.POST)
//    public String addNewTodoPage(@RequestParam String description , ModelMap model){
    public String addNewTodoPage(ModelMap model , @Valid @ModelAttribute("todo") ToDo todo , BindingResult result){
        if(result.hasErrors()){
            return "todo";
        }
        String username = (String)model.get("name");
        toDoService.addToDo(username , todo.getDescription() , todo.getDate(),false);
        return "redirect:list-todos";
    }

    @RequestMapping(value = "/delete-todo")
    public String deleteTodo(@RequestParam int id) {
        //Delete todo
        toDoService.deleteById(id);
        return "redirect:list-todos";
    }

    @RequestMapping(value="/update-todo",method = RequestMethod.GET)
    public String showUpdateTodoPage(@RequestParam int id , ModelMap model) {
        ToDo todo = toDoService.findById(id);
        model.addAttribute("todo",todo);
        return "todo";
    }

    @RequestMapping(value="/update-todo",method = RequestMethod.POST)
    public String updateTodo(ModelMap model , @Valid @ModelAttribute("todo") ToDo todo , BindingResult result) {
        if(result.hasErrors()){
            return "todo";
        }
        String username = (String)model.get("name");
        todo.setUsername(username);
        toDoService.updateTodo(todo);
        return "redirect:list-todos";

    }
}
