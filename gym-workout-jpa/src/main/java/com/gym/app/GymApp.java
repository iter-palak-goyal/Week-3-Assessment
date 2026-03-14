
package com.gym.app;

import jakarta.persistence.*;
import java.util.*;

public class GymApp {

 public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);

  EntityManagerFactory emf =
   Persistence.createEntityManagerFactory("gymPU");

  EntityManager em = emf.createEntityManager();

  em.getTransaction().begin();

  // ADD MEMBER WITH WORKOUT
  String name = sc.next();
  String membership = sc.next();
  String exercise = sc.next();
  int duration = sc.nextInt();
  String date = sc.next();

  Member m = new Member();
  m.setName(name);
  m.setMembershipType(membership);

  Workout w = new Workout();
  w.setExerciseName(exercise);
  w.setDuration(duration);
  w.setWorkoutDate(date);
  w.setMember(m);

  List<Workout> list = new ArrayList<>();
  list.add(w);

  m.setWorkouts(list);

  em.persist(m);

  System.out.println("Member added successfully");

  // SEARCH MEMBER
  int id = sc.nextInt();

  Member member = em.find(Member.class, id);

  if(member != null){

   System.out.println("ID: " + member.getId());
   System.out.println("Name: " + member.getName());
   System.out.println("Membership: " + member.getMembershipType());

   System.out.println("Workouts:");

   for(Workout wk : member.getWorkouts()){

    System.out.println("  Exercise: " + wk.getExerciseName());
    System.out.println("  Duration: " + wk.getDuration());
    System.out.println("  Date: " + wk.getWorkoutDate());

   }
  }

  // UPDATE WORKOUT
  int memberId = sc.nextInt();
  int workoutId = sc.nextInt();
  int newDuration = sc.nextInt();

  Workout workout = em.find(Workout.class, workoutId);

  if(workout != null){

   workout.setDuration(newDuration);
   em.merge(workout);

   System.out.println("Workout updated successfully");
  }

  // DELETE MEMBER
  int deleteId = sc.nextInt();

  Member delMember = em.find(Member.class, deleteId);

  if(delMember != null){

   em.remove(delMember);

   System.out.println("Member deleted successfully");
  }

  em.getTransaction().commit();

  em.close();
  emf.close();
 }
}

