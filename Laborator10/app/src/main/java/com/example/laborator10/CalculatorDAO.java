package com.example.laborator10;

import java.util.List;

public interface CalculatorDAO {

    long insertCalculator(Calculator calculator);

    List<Calculator> getAllCalculatoare();

    Calculator getCalculatorByProducator(String producator);

    int updateCalculator(Calculator calculator);

    int deleteCalculator(int id);
}