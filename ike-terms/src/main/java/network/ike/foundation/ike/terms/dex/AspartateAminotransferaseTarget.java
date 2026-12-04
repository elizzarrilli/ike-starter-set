/*
 * Copyright © 2026 IKE Network (support@ike.network)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package network.ike.foundation.ike.terms.dex;

import dev.ikm.tinkar.common.id.PublicIds;
import dev.ikm.tinkar.entity.builder.ActiveStamp;
import dev.ikm.tinkar.entity.builder.KnowledgeSet;
import dev.ikm.tinkar.terms.KernelConcept;
import dev.ikm.tinkar.terms.KernelPattern;

import java.util.UUID;

/** The "Aspartate aminotransferase target" concept of the Device Extension (DeX) starter set (Alinity AST change set). */
final class AspartateAminotransferaseTarget {

    private AspartateAminotransferaseTarget() {
    }

    /**
     * Composes this section's declarations into the session.
     *
     * @param set the knowledge set (the session)
     */
    static void compose(KnowledgeSet set) {
        ActiveStamp inception = network.ike.foundation.ike.terms.Ike.DEX_INCEPTION;

        // The data names this concept "Aspartate aminotransferase  (Target)". The bindings generator drops a trailing parenthetical,
        // which made it collide with its sibling "Aspartate aminotransferase (Analyte)", so it is named "Aspartate aminotransferase target" here.
        set.concept("Aspartate aminotransferase target", PublicIds.of(UUID.fromString("6b24f4bf-d757-453c-a6ec-d086f61da9ab"))).at(inception)
                .semantic(KernelPattern.DESCRIPTION_PATTERN, PublicIds.of(UUID.fromString("00ee8a77-f3a3-4e89-b31c-0ff747e29093")), KernelConcept.ENGLISH_LANGUAGE, "Aspartate aminotransferase target", KernelConcept.DESCRIPTION_NOT_CASE_SENSITIVE, KernelConcept.FULLY_QUALIFIED_NAME_DESCRIPTION_TYPE)
                .semantic(KernelPattern.DESCRIPTION_PATTERN, PublicIds.of(UUID.fromString("5d374a68-7041-44fa-9838-8913649c8347")), KernelConcept.ENGLISH_LANGUAGE, "AST (Target)", KernelConcept.DESCRIPTION_NOT_CASE_SENSITIVE, KernelConcept.REGULAR_NAME_DESCRIPTION_TYPE)
                .statedAxioms(PublicIds.of(UUID.fromString("1a5f3631-7304-4473-aa14-4cb1bf0b7f77")), leb -> leb.NecessarySet(leb.And(leb.ConceptAxiom(DexTerm.TARGET))))
                // The change set carries no DeX membership semantic for this concept, so its identity is derived
                // from the set's namespace.
                .semantic(DexTerm.DEVICE_EXTENSION_MEMBERSHIP_PATTERN,
                        PublicIds.of(set.uuidFor("Aspartate aminotransferase target DeX membership")))
                ;
    }
}
