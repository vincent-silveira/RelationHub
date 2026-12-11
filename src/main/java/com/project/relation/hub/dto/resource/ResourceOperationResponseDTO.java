package com.project.relation.hub.dto.resource;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResourceOperationResponseDTO {
    private Long id;
    private Long collectionId;
    private String message;
}
