package com.gemstones.commands;

//Базовий інтерфейс для реалізації паттерну "Команда"
public interface Command {
    String getKey();
    String getDescription();
    void execute(String[] args);
}