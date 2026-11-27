package org.example;

import org.example.entity.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

       WordCounter.calculatedWord();
    }

    public static List<Employee> findDuplicates(List<Employee> list){
        List<Employee> duplicates = new ArrayList<>();

        for (int i=0; i<list.size()-1; i++){
            for (int j=i+1; j< list.size(); j++){
                if(list.get(i).equals(list.get(j))) duplicates.add(list.get(i));
            }
        }
        return duplicates;
    }

    public static Map<Integer, Employee> findUniques(List<Employee> list) {
        Map<Integer, Employee> result = new HashMap<>();

        for (Employee employee : list) {
            if (employee == null) continue;
            result.putIfAbsent(employee.getId(), employee);
        }

        return result;
    }

    public static List<Employee> removeDuplicates(List<Employee> list){

        List<Employee> result = new LinkedList<>();
        List<Employee> duplicates = findDuplicates(list);

        for (Employee employee:list){
            if (duplicates.contains(employee) || employee == null) continue;
            else result.add(employee);
        }

        return result;
    }
}