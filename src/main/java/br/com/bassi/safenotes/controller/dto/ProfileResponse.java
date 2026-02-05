package br.com.bassi.safenotes.controller.dto;

import java.util.List;

public record ProfileResponse(Long userId,
                              String username,
                              Integer tokeVersion ,
                              List<String> scopes,
                              List<String> roles) {
}
