package oy.interact.tira.student;

import java.util.Comparator;

import oy.interact.tira.util.Pair;

public class CodeWordsComparator implements Comparator <Pair<String, Integer>> {
    @Override 
    public int compare(Pair<String, Integer> pair1,  Pair<String, Integer> pair2){
        return pair2.getValue().compareTo(pair1.getValue());
    }
}
