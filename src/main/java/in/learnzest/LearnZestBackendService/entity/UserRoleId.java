package in.learnzest.LearnZestBackendService.entity;

// UserRoleId.java (Composite PK class)
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class UserRoleId implements Serializable {
    private Integer userId;
    private Integer roleId;
}
