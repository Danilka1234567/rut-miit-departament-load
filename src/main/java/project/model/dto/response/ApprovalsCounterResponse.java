package project.model.dto.response;

import java.util.List;

public record ApprovalsCounterResponse(
   long total,
   List<KindCounter> byKind
) {

    public record KindCounter(
            String kind,
            long count
    ){}

}