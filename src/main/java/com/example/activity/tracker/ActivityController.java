package com.example.activity.tracker;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/activities")

public class ActivityController {
    private List<Activity>activityList = new ArrayList<>();
    private int idCounter =103;
    public ActivityController(){
        activityList.add(new Activity(101, "U001","daily check-in", "completed","2026-12-01"));
        activityList.add(new Activity(102, "U002","Profile Update", "Pending","2026-12-02"));
    }
    @GetMapping
    public List<Activity>getActivities(){
        return activityList;
    }

@GetMapping("/{id}")
public ResponseEntity<Object>getActivityById(@PathVariable int id){
    for(int i=0; i<activityList.size(); i++){
        Activity act = activityList.get(i);
        if(act.getId() == id){
            return new ResponseEntity<>(act, HttpStatus.OK);
        } 
    }
    Map<String,String> response = new HashMap<>();
    response.put("message", "Activity not found");
    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
}
@PostMapping
public ResponseEntity<Object> addActivity(@RequestBody Activity activity) {
        if (activity.getUserId() == null || activity.getUserId().trim().isEmpty() ||
            activity.getActivityName() == null || activity.getActivityName().trim().isEmpty() ||
            activity.getStatus() == null || activity.getStatus().trim().isEmpty()) {

            Map<String, String> response = new HashMap<>();
            response.put("message", "Please provide userId, activityName and status");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        activity.setId(idCounter);
        idCounter++;
        activity.setCreatedAt(LocalDate.now().toString());
        activityList.add(activity);

        return new ResponseEntity<>(activity, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateActivityStatus(@PathVariable int id, @RequestBody Map<String, String> requestBody) {
        String newStatus = requestBody.get("status");

        if (newStatus == null || newStatus.trim().isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Status is required");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        for (int i = 0; i < activityList.size(); i++) {
            Activity act = activityList.get(i);
            if (act.getId() == id) {
                act.setStatus(newStatus);
                return new ResponseEntity<>(act, HttpStatus.OK);
            }
        }

        Map<String, String> response = new HashMap<>();
        response.put("message", "Activity not found");
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}