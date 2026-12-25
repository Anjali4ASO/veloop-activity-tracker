package com.example.activity.tracker;

public class Activity {
    private int id;
    private String userId;
    private String activityName;
    private String status;
    private String createdAt;
     public Activity(){
     }
     public Activity(int id, String userId, String activityName,String status, String createdAt){
        this.id = id;
        this.userId = userId;
        this.activityName = activityName;
        this.status = status;
        this.createdAt = createdAt;
     }
     public int getId(){
        return  id;
     }
     public void setId(int id){
        this.id = id;
     }
     public String getUserId(){
        return  userId;
     }
     public void setUserId(String userId){
        this.userId = userId;
     }
     public String getActivityName(){
        return  activityName;
     }
       public  void setActivityName(String activityName){
        this.activityName = activityName;
       }
       public  String getStatus(){
        return status;
       }
       public  void setStatus(String status){
        this.status = status;
       }
       public String getCreatedAt(){
        return createdAt;
       }
       public void setCreatedAt(String createdAt){
        this.createdAt = createdAt;
       }
}
