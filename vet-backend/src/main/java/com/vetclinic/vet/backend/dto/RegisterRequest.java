package com.vetclinic.vet.backend.dto;

public record RegisterRequest(String username, String password, String fullName, String role) {
}