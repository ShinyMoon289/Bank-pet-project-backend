package com.example.kursachback2025.Utils.UtilClasses;

import com.example.kursachback2025.Models.PersonInfo;
import com.example.kursachback2025.Models.User;

import java.time.LocalDate;

public record RegisterRequest (
		LocalDate registered,
		User user
){
}
