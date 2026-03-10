package ai;

import com.cfg.gifthelper.core.domain.GiftIdea;
import com.cfg.gifthelper.core.domain.GiftRequest;

import java.util.List;

public interface AiService {
    List<GiftIdea> generateIdeas(GiftRequest request);
}
