package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.UserDTO;
import org.example.service.UserService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/user")
@PreAuthorize("@authorizationService.checkAccess(T(org.example.domain.RoleType).ADMIN) "
        + "|| @authorizationService.checkAccess(T(org.example.domain.RoleType).USER_EDITOR)")
public class UserRestController {

    private final UserService userService;

    /**
     * Получение информации о пользователе
     *
     * @param id идентификатор пользователя
     * @return данные пользователя
     */
    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) {
        return userService.get(id);
    }

    /**
     * Получение страницы с пользователями
     *
     * @param pageable разбиение на страницы
     * @return страницу с данными пользователей
     */
    @GetMapping
    public Page<UserDTO> getPage(@ParameterObject Pageable pageable) {
        return userService.getPage(pageable);
    }

    /**
     * Сохранение пользователя (при создании не нужно указывать id, при обновлении - нужно)
     *
     * @param userDTO данные сохраняемого пользователя
     * @return данные сохраненного пользователя
     */
    @PostMapping
    public UserDTO save(@RequestBody UserDTO userDTO) {
        return userService.save(userDTO);
    }

}
