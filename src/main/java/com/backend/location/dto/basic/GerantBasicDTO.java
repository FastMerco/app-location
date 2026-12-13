package com.backend.location.dto.basic;

import com.backend.location.enums.RoleGerant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class GerantBasicDTO {

    private Long idGerant;
    private  String nomGerant;
    private  String login;
    private String motPasse;
    private RoleGerant role;

}
