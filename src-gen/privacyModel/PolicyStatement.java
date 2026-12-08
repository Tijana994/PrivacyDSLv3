/**
 */
package privacyModel;

import java.util.Date;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Policy Statement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link privacyModel.PolicyStatement#getWhen <em>When</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getWho <em>Who</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getWhy <em>Why</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getWhat <em>What</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getHow <em>How</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getWhose <em>Whose</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getWhom <em>Whom</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getWhere <em>Where</em>}</li>
 *   <li>{@link privacyModel.PolicyStatement#getCausedBy <em>Caused By</em>}</li>
 * </ul>
 *
 * @see privacyModel.PrivacyModelPackage#getPolicyStatement()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DateShouldBeDefinedForAccessAction DateShouldBeDefinedForStoreAction WhereShouldBeDefinedForTransferAction CourtApprovalOrLegalProvisionIsNeededForPublicInterestPurpose ControllerApprovalIsNeededForLegitimateInterestsPurpose ControllerApprovalIsNeededForProtectTheVitalInterestsOfTheDataSubjectPurpose StopProcessingPurposeForActionStopProcessing ExpiredDocument MissingConsentForCollecting UndefinedPurposeForActionOrUserDoesNotHavePermission ExpiredConsent ExpiredConsentForCollecting WithdrawnConsent JuvenileDataShouldBeUsedWithDocumentOfTypeChildCustodyProvidedByResponsiblePerson ProcessingOfSpecialCategories SubjectShouldBeNotifiedAboutCollecting SubjectShouldBeNotifiedAboutTransferToThirdCountry CausedByShouldBeDefinedForRectificationAction SubjectShouldBeNotifiedAboutExecutedErasure SubjectShouldBeNotifiedAboutExecutedRectification WhomShouldBeDefinedForTransfer MissingConsentOrContractForDataPortability SubjectShouldBeNotifiedAboutStopProcessing CausedByShouldBeDefinedForStopProcessingAction MissingConsentOrTransferCertificate MissingContractForContractPerformance ExpiredContract LegalProvisionIsNeededForLegalObligationPurpose ProcessingAfterErasureDate ProcessingOfCriminalConvictionData NotForProfitBodyDataShouldNotBeTransferred CausedByAndDateShouldBeDefinedForRestriction ProcessingDuringRestriction SubjectShouldBeNotifiedBeforeLiftingRestriction RestrictionShouldNotBeLiftedBeforeObjectionDecision DateShouldBeDefinedForCollectingAction RecipientsShouldBeNotifiedAboutExecutedErasure RecipientsShouldBeNotifiedAboutExecutedRectification MissingContractWithProcessor'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot DateShouldBeDefinedForAccessAction='Tuple {\n\tmessage : String = \'Date should be defined\',\n\tstatus : Boolean = \n\t\t\tdateShouldBeDefinedForType(Action::Access)\n}.status' DateShouldBeDefinedForStoreAction='Tuple {\n\tmessage : String = \'Date should be defined\',\n\tstatus : Boolean = \n\t\t\tdateShouldBeDefinedForType(Action::Store)\n}.status' WhereShouldBeDefinedForTransferAction='Tuple {\n\tmessage : String = \'Where should be defined\',\n\tstatus : Boolean = \n\t\t\tif(not(self.what = null) and self.what.actions-&gt;exists(action| action = Action::Transfer)) then\n\t\t\t\t\tnot(self.where = null)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' CourtApprovalOrLegalProvisionIsNeededForPublicInterestPurpose='Tuple {\n\tmessage : String = \'Based on Art6(1)(e) and Art6(3)\',\n\tstatus : Boolean = \n\t\t\tdocumentIsNeededForPurpose(DocumentType::CourtApproval,ProcessingReason::PublicInterest) or\n\t\t\tdocumentIsNeededForPurpose(DocumentType::LegalProvision,ProcessingReason::PublicInterest)\n}.status' ControllerApprovalIsNeededForLegitimateInterestsPurpose='Tuple {\n\tmessage : String = \'Based on Art6(1)(f)\',\n\tstatus : Boolean = \n\t\t\tdocumentIsNeededForPurpose(DocumentType::ControllerApproval,ProcessingReason::LegitimateInterests)\n}.status' ControllerApprovalIsNeededForProtectTheVitalInterestsOfTheDataSubjectPurpose='Tuple {\n\tmessage : String = \'Based on Art6(1)(d)\',\n\tstatus : Boolean = \n\t\t\tdocumentIsNeededForPurpose(DocumentType::ControllerApproval,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject)\n}.status' StopProcessingPurposeForActionStopProcessing='\n\t\t\tif(not(self.what.actions-&gt;exists(act| act = Action::StopProcessing))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tself.hasProcessingReason(ProcessingReason::StopProcessing)\n\t\t\tendif' ExpiredDocument='\n\t\t\tif(self.how = null or self.when = null or not(self.how.documents-&gt;notEmpty())) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tself.how.documents-&gt;forAll(document|\n\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, document.startDate))\n\t\t\t\t\tand\n\t\t\t\t\t(document.terminationDate = null or self.processingEndsBy(document.terminationDate))\n\t\t\t\t)\n\t\t\tendif' MissingConsentForCollecting='Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or not(self.what.actions-&gt;exists(action| action = Action::Collecting))) then\n\t\t\t\ttrue\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::LegalObligation)) then\n\t\t\t\ttrue\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::PublicInterest)) then\n\t\t\t\tnot(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::CourtApproval or doc.documentType = DocumentType::LegalProvision)\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::LegitimateInterests) or\n\t\t\t\tself.hasProcessingReason(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject)) then\n\t\t\t\tnot(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::ControllerApproval)\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::ContractPerformance)) then\n\t\t\t\ttrue\n\t\t\telse if(self.whose.type = PrincipalType::NaturalPerson and self.whose.age &lt; PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\tnot(self.how = null) and not(self.how.consent = null) and self.whose.responsiblePersons-&gt;exists(person| self.how.consent.providedBy = person)\n\t\t\telse \n\t\t\t\tnot(self.how = null) and not(self.how.consent = null) and (self.how.consent.providedBy = self.whose or self.whose.responsiblePersons-&gt;exists(person| self.how.consent.providedBy = person))\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n}.status' UndefinedPurposeForActionOrUserDoesNotHavePermission='Tuple {\n\tmessage : String = \'Based on Art6 and Art9\',\n\tstatus : Boolean = \n\t\tif(self.whose = null or self.when = null or self.what.actions-&gt;exists(act| act = Action::Collecting or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction)) then\n\t\t\ttrue\n\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\tself.what.datas-&gt;forAll(data|\n\t\t\t\tlet statements = privacyPolicy.policyStatements-&gt;select(st| \n\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose \n\t\t\t\t\tand st.what.actions-&gt;exists(act| act = Action::Collecting) and st.what.datas-&gt;exists(d| d = data))\n\t\t\t\tin \n\t\t\t\tif(statements-&gt;isEmpty()) then \n\t\t\t\t\ttrue\n\t\t\t\telse if(self.why = null) then\n\t\t\t\t\tfalse\n\t\t\t\telse\n\t\t\t\t\tstatements-&gt;exists(st|\n\t\t\t\t\t\t(privacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when) or\n\t\t\t\t\t\t\t((self.what.actions-&gt;exists(act| act = Action::Erasure) or self.isResearchWithSafeguards()) and privacyPolicy.privacyPolicyHelper.hasDefinedEnd(st.when) and\n\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, privacyPolicy.privacyPolicyHelper.endOfTime(st.when)))))\n\t\t\t\t\t\tand (not(st.whom = null) and (self.who.equals(st.whom) or st.whom.equals(self.who) \n\t\t\t\t\t\t\tor self.who.equals(st.whose) or st.whose.responsiblePersons-&gt;exists(responsiblePerson| responsiblePerson = self.who)))\n\t\t\t\t\t\tand (let reasons = Sequence{ProcessingReason::PublicInterest, ProcessingReason::LegitimateInterests, ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance, ProcessingReason::PublicHealth,\n\t\t\t\t\t\t\t\tProcessingReason::Research, ProcessingReason::StatisticalPurposes} in\n\t\t\t\t\t\t\tself.why.allPurposes()-&gt;exists(p| reasons-&gt;includes(p.processingReason)) or\n\t\t\t\t\t\t\t(not(st.why = null) and self.why.allPurposes()-&gt;forAll(p| st.why.isValid(p))))\n\t\t\t\t\t)\n\t\t\t\tendif\n\t\t\t\tendif\n\t\t\t)\n\t\tendif\n}.status' ExpiredConsent='Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.when = null or self.what.actions-&gt;exists(act| act = Action::Collecting or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tself.what.datas-&gt;forAll(data |\n\t\t\t\t\tlet statements = privacyPolicy.policyStatements-&gt;select(st| \n\t\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose and \n\t\t\t\t\t\t(self.who.equals(st.who) or (not(st.who = null) and st.who.equals(self.who)) or \n\t\t\t\t\t\t(not(st.whom = null) and (self.who.equals(st.whom) or st.whom.equals(self.who)))) and \n\t\t\t\t\t\tst.what.actions-&gt;exists(act| act = Action::Collecting) and st.what.datas-&gt;exists(d| d = data))\n\t\t\t\t\t\tin \n\t\t\t\t\t\tlet overlapping = statements-&gt;select(st| privacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when)) in\n\t\t\t\t\t\tif(overlapping-&gt;isEmpty()) then\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\toverlapping-&gt;exists(st|\n\t\t\t\t\t\t\t\t\tif(self.why = null \n\t\t\t\t\t\t\t\t\t\tor \n\t\t\t\t\t\t\t\t\t\tlet reasons = Sequence{ProcessingReason::PublicInterest,ProcessingReason::LegitimateInterests,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\t\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\t\t\t\t\t\t\t\t\tself.why.allPurposes()-&gt;exists(p| reasons-&gt;includes(p.processingReason))) then\n\t\t\t\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\t\t\t\telse\n\t\t\t\t\t\t\t\t\t\tnot(st.how = null) and not(st.how.consent = null) and\n\t\t\t\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, st.how.consent.startDate)) and\n\t\t\t\t\t\t\t\t\t\t(st.how.consent.terminationDate = null or self.processingOfDataEndsBy(data, st.how.consent.terminationDate))\n\t\t\t\t\t\t\t\t\tendif\n\t\t\t\t\t\t\t)\n\t\t\t\t\t\tendif\n\t\t\t\t)\n\t\t\tendif\n}.status' ExpiredConsentForCollecting='Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.when = null or not(self.what.actions-&gt;exists(act| act = Action::Collecting)) or self.how = null or self.how.consent = null) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tif(self.why = null \n\t\t\t\t\tor \n\t\t\t\t\tlet reasons = Sequence{ProcessingReason::PublicInterest,ProcessingReason::LegitimateInterests,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\t\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\t\t\t\tself.why.allPurposes()-&gt;exists(p| reasons-&gt;includes(p.processingReason))) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, self.how.consent.startDate))\n\t\t\t\t\tand\n\t\t\t\t\t(self.how.consent.terminationDate = null or self.processingEndsBy(self.how.consent.terminationDate))\n\t\t\t\tendif\n\t\t\tendif\n}.status' WithdrawnConsent='Tuple {\n\tmessage : String = \'Based on Art7\',\n\tstatus : Boolean = \n\t\tif(self.whose = null or self.when = null or self.what.actions-&gt;exists(act| act = Action::Collecting or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction or act = Action::Erasure)) then\n\t\t\ttrue\n\t\telse if(self.why = null \n\t\t\tor \n\t\t\tlet reasons = Sequence{ProcessingReason::PublicInterest,ProcessingReason::LegitimateInterests,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\tself.why.allPurposes()-&gt;exists(p| reasons-&gt;includes(p.processingReason))\n\t\t\t) then\n\t\t\ttrue\n\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\tself.what.datas-&gt;forAll(data|\n\t\t\t\tlet statements = privacyPolicy.policyStatements-&gt;select(st: PolicyStatement| \n\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose and \n\t\t\t\t\t(self.who.equals(st.who) or (not(st.who = null) and st.who.equals(self.who)) or \n\t\t\t\t\t(not(st.whom = null) and (self.who.equals(st.whom) or st.whom.equals(self.who)))) and \n\t\t\t\t\tst.what.actions-&gt;exists(act| act = Action::Collecting) and st.what.datas-&gt;exists(d| d = data) and\n\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when))\n\t\t\t\tin \n\t\t\t\tlet consentStatements = statements-&gt;select(st| not(st.how = null) and not(st.how.consent = null)) in\n\t\t\t\tconsentStatements-&gt;isEmpty() or\n\t\t\t\tconsentStatements-&gt;exists(st|\n\t\t\t\t\tnot(privacyPolicy.allComplaints-&gt;exists(complaint| complaint.action.oclIsTypeOf(Withdraw) and \n\t\t\t\t\t\tlet withdrawal : Withdraw = complaint.action.oclAsType(Withdraw) in\n\t\t\t\t\t\twithdrawal.subject = st.how.consent and\n\t\t\t\t\t\tif(self.when.oclIsKindOf(TimeStatement) and (self.when.oclAsType(TimeStatement).preposition = TimePreposition::from or\n\t\t\t\t\t\t\tself.when.oclAsType(TimeStatement).preposition = TimePreposition::after)) then\n\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.isDateBeforeInterval(self.when, complaint.when) or\n\t\t\t\t\t\t\t(privacyPolicy.privacyPolicyHelper.isDateInInterval(self.when, complaint.when) and\n\t\t\t\t\t\t\tnot(privacyPolicy.policyStatements-&gt;exists(stopStatement| \n\t\t\t\t\t\t\t\tnot(stopStatement.when = null) and\n\t\t\t\t\t\t\t\tstopStatement.what.actions-&gt;exists(act| act = Action::StopProcessing) and \n\t\t\t\t\t\t\t\tstopStatement.what.datas-&gt;exists(d| d = data) and not(stopStatement.causedBy = null) and \n\t\t\t\t\t\t\t\tstopStatement.causedBy.action = withdrawal and\n\t\t\t\t\t\t\t\tself.processingOfDataEndsBy(data, privacyPolicy.privacyPolicyHelper.endOfTime(stopStatement.when)))))\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(self.when, complaint.when)\n\t\t\t\t\t\tendif\n\t\t\t\t\t))\n\t\t\t\t)\n\t\t\t)\n\t\tendif\n\t\tendif\n}.status' JuvenileDataShouldBeUsedWithDocumentOfTypeChildCustodyProvidedByResponsiblePerson='Tuple {\n\tmessage : String = \'Based on Art8 and national law\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions-&gt;exists(action| action = Action::Collecting)) or\n\t\t\t\tself.how = null or self.how.consent = null) then\n\t\t\t\ttrue\n\t\t\telse if(self.whose.type = PrincipalType::NaturalPerson and self.whose.age &lt; PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\tif(self.how = null or self.whose.responsiblePersons-&gt;isEmpty() or self.how.documents-&gt;isEmpty() or \n\t\t\t\t\tnot(self.how.documents-&gt;exists(document| document.documentType = DocumentType::ChildCustody and self.whose.responsiblePersons-&gt;exists(p|p=document.providedBy)))\n\t\t\t\t) then \n\t\t\t\t\tfalse\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\t\tendif\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n\t\t\tendif\n}.status' ProcessingOfSpecialCategories='Tuple {\n\tmessage : String = \'Based on Art9\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or self.what.actions-&gt;exists(action | action = Action::StopProcessing or action = Action::RestrictProcessing or action = Action::LiftRestriction or action = Action::Erasure)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tself.what.datas-&gt;forAll(data| \n\t\t\t\tlet specialCategories : Sequence(DataType) = Sequence{DataType::Biometric, DataType::Genetic, DataType::Health, DataType::PoliticalOpinion, \n\t\t\t\t\tDataType::RacialOrEthnicOrigin, DataType::Beliefs, DataType::Religious, DataType::SexLife, DataType::TradeUnionMembership\n\t\t\t\t} in\n\t\t\t\tif(specialCategories-&gt;includes(data.privacydata.type)) then\n\t\t\t\t\tself.hasExplicitConsentFor(data)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::ExercisingSpecificRights)\n\t\t\t\t\tor (not(self.why = null) and self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\tSequence{ProcessingReasonSubtype::PhysicallyIncapable, ProcessingReasonSubtype::LegallyIncapable}))\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::PublicInterest)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::PublicHealth)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::Research)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::StatisticalPurposes)\n\t\t\t\t\tor (self.hasProcessingReason(ProcessingReason::NotForProfitBodyActivity) and not(self.whose = null) and\n\t\t\t\t\t\t(let owner : Principal = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().owner in not(owner = null) and owner.equals(self.whose)))\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::HealthCare)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::LegalClaims)\n\t\t\t\t\tor data.origin = DataOrigin::MadePublicByDataSubject\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\t\tendif\n\t\t\t)\n\t\t\tendif\n}.status' SubjectShouldBeNotifiedAboutCollecting='Tuple {\n\tmessage : String = \'Based on Art14\',\n\tstatus : Boolean = \n\t\t\tif(not(self.what = null) and self.what.actions-&gt;exists(action| action = Action::Collecting) and self.what.datas-&gt;exists(data| data.origin &lt;&gt; DataOrigin::DataSubject)) then\n\t\t\t\tif((((not(self.why = null) and \n\t\t\t\t(self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::PublicInterest,Sequence{ProcessingReasonSubtype::None}) or\n\t\t\t\t\tself.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::Research,Sequence{ProcessingReasonSubtype::Statistical, \n\t\t\t\t\t\tProcessingReasonSubtype::Historical,ProcessingReasonSubtype::Scientific})))\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::StatisticalPurposes))\n\t\t\t\t\tand not(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::ControllerApproval))\n\t\t\t\t\tor (not(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::LegalProvision))\n\t\t\t\t)then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\t\tprivacyPolicy.notifications-&gt;exists(notification| notification.type = NotificationType::DataCollecting \n\t\t\t\t\t\tand self.informsDataSubject(notification) and\n\t\t\t\t\t\t(notification.causedBy = self or\n\t\t\t\t\t\t(not(notification.when = null) and notification.causedBy.oclIsKindOf(PolicyStatement) and not(self.why = null) and\n\t\t\t\t\t\t\tlet earlier : PolicyStatement = notification.causedBy.oclAsType(PolicyStatement) in\n\t\t\t\t\t\t\tnot(earlier.whose = null) and earlier.whose = self.whose and not(earlier.what = null) and not(earlier.why = null) and\n\t\t\t\t\t\t\tearlier.what.actions-&gt;exists(action| action = Action::Collecting) and\n\t\t\t\t\t\t\tearlier.what.datas-&gt;includesAll(self.what.datas-&gt;select(data| data.origin &lt;&gt; DataOrigin::DataSubject)) and\n\t\t\t\t\t\t\tearlier.why.allPurposes()-&gt;collect(p| p.processingReason)-&gt;includesAll(self.why.allPurposes()-&gt;collect(p| p.processingReason)) and\n\t\t\t\t\t\t\t(self.when = null or privacyPolicy.privacyPolicyHelper.areDatesOverlap(self.when, notification.when))))\n\t\t\t\t\t)\n\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' SubjectShouldBeNotifiedAboutTransferToThirdCountry='Tuple {\n\tmessage : String = \'Based on Art13(1)(f) and Art14(1)(f)\',\n\tstatus : Boolean = \n\t\t\tif(self.isTransferToThirdCountry()) then\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\t\tprivacyPolicy.notifications-&gt;exists(notification| notification.type = NotificationType::ThirdPartyTransfer \n\t\t\t\t\t\tand notification.causedBy = self and self.informsDataSubject(notification) and\n\t\t\t\t\t\t(self.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, notification.when)))\n\t\t\t\t\t)\n\t\t\t\t\tor\n\t\t\t\t\t(not(self.whose = null) and\n\t\t\t\t\tnot(self.what.actions-&gt;exists(act| act = Action::Transfer) and not(self.where = null) and not(self.where.destination = null)) and\n\t\t\t\t\tself.what.providers-&gt;select(p| not(p.located = null) and not(privacyPolicy.privacyPolicyHelper.isInEEA(p.located)))-&gt;forAll(p|\n\t\t\t\t\t\tprivacyPolicy.notifications-&gt;exists(notification| notification.type = NotificationType::ThirdPartyTransfer\n\t\t\t\t\t\t\tand not(notification.causedBy = null) and notification.causedBy.oclIsKindOf(PolicyStatement) and self.informsDataSubject(notification) and\n\t\t\t\t\t\t\t(let statement : PolicyStatement = notification.causedBy.oclAsType(PolicyStatement) in\n\t\t\t\t\t\t\t\tstatement.whose = self.whose and not(statement.what = null) and statement.what.providers-&gt;includes(p) and\n\t\t\t\t\t\t\t\tstatement.what.datas-&gt;includesAll(self.what.datas)) and\n\t\t\t\t\t\t\t(self.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, notification.when))))))\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' CausedByShouldBeDefinedForRectificationAction='Tuple {\n\tmessage : String = \'Based on Art16\',\n\tstatus : Boolean = \n\t\t\tcausedByShouldBeDefinedForType(Action::Rectification)\n}.status' SubjectShouldBeNotifiedAboutExecutedErasure='Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(what.actions-&gt;exists(action| action = Action::Erasure) and not(self.causedBy = null)) then\n\t\t\t\t\tPrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().notifications-&gt;exists(notification| notification.causedBy = self and\n\t\t\t\t\t\tnotification.type = NotificationType::ExecutedErasure and\n\t\t\t\t\t\tself.informsDataSubject(notification)\n\t\t\t\t\t)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' SubjectShouldBeNotifiedAboutExecutedRectification='Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(what.actions-&gt;exists(action| action = Action::Rectification)) then\n\t\t\t\t\tPrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().notifications-&gt;exists(notification| notification.causedBy = self and\n\t\t\t\t\t\tnotification.type = NotificationType::ExecutedRectification and\n\t\t\t\t\t\tself.informsDataSubject(notification)\n\t\t\t\t\t)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' WhomShouldBeDefinedForTransfer='Tuple {\n\tmessage : String = \'Based on Arts 44-50\',\n\tstatus : Boolean = \n\t\t\tif(not(self.what = null) and self.what.actions-&gt;exists(action| action = Action::Transfer)) then\n\t\t\t\t\tnot(self.whom = null)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' MissingConsentOrContractForDataPortability='Tuple {\n\tmessage : String = \'Based on Art20 and Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions-&gt;exists(action| action = Action::DataPortability))) then\n\t\t\t\ttrue\n\t\t\telse if(not(self.what.datas-&gt;forAll(d| d.origin = DataOrigin::DataSubject))) then\n\t\t\t\tfalse\n\t\t\telse\n\t\t\t\tself.what.datas-&gt;forAll(data| self.isBasedOnConsentOrContract(data))\n\t\t\tendif\n\t\t\tendif\n}.status' SubjectShouldBeNotifiedAboutStopProcessing='Tuple {\n\tmessage : String = \'Based on Art12 and Art21\',\n\tstatus : Boolean = \n\t\t\tif(what.actions-&gt;exists(action| action = Action::StopProcessing) and not(self.causedBy = null) and\n\t\t\t\tnot(self.causedBy.action.oclIsKindOf(Withdraw))) then\n\t\t\t\t\tPrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().notifications-&gt;exists(notification| notification.type = NotificationType::StopProcessing and \n\t\t\t\t\t\tnotification.causedBy = self and self.informsDataSubject(notification)\n\t\t\t\t\t)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status' CausedByShouldBeDefinedForStopProcessingAction='Tuple {\n\tmessage : String = \'Based on Art21\',\n\tstatus : Boolean = \n\t\t\tcausedByShouldBeDefinedForType(Action::StopProcessing)\n}.status' MissingConsentOrTransferCertificate='Tuple {\n\tmessage : String = \'Based on Art45, Art46, Art47 and Art49(1)\',\n\tstatus : Boolean = \n\t\t\tif(not(self.isTransferToThirdCountry())) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\t(not(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::TransferCertificate)) or\n\t\t\t\t(not(self.how = null) and not(self.how.consent = null) and self.how.consent.type = ConsentType::Explicit and not(self.whose = null) and\n\t\t\t\t\t(self.how.consent.providedBy = self.whose or self.whose.responsiblePersons-&gt;includes(self.how.consent.providedBy))) or\n\t\t\t\t(self.hasProcessingReason(ProcessingReason::ContractPerformance) and self.isContractProvidedBySubject()) or\n\t\t\t\tself.hasProcessingReason(ProcessingReason::LegalClaims) or\n\t\t\t\t(not(self.why = null) and\n\t\t\t\t((self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::PublicInterest, Sequence{ProcessingReasonSubtype::Prevention, ProcessingReasonSubtype::Investigation, ProcessingReasonSubtype::Detection,\n\t\t\t\t\tProcessingReasonSubtype::Prosecution, ProcessingReasonSubtype::PreventionOfThreats, ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other}) and\n\t\t\t\t\tnot(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::LegalProvision)) or\n\t\t\t\tself.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject, Sequence{ProcessingReasonSubtype::PhysicallyIncapable,\n\t\t\t\t\tProcessingReasonSubtype::LegallyIncapable}))) or\n\t\t\t\t(not(self.what.actions-&gt;exists(act| act = Action::Transfer) and not(self.where = null) and not(self.where.destination = null)) and\n\t\t\t\t(let privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tself.what.providers-&gt;select(p| not(p.located = null) and not(privacyPolicy.privacyPolicyHelper.isInEEA(p.located)))-&gt;forAll(p|\n\t\t\t\t\tprivacyPolicy.allContracts-&gt;exists(contract| contract.provider = p and\n\t\t\t\t\t\t(self.when = null or (not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, contract.startDate)) and\n\t\t\t\t\t\t(contract.terminationDate = null or self.processingEndsBy(contract.terminationDate)))) and\n\t\t\t\t\t\tcontract.documents-&gt;exists(doc| doc.documentType = DocumentType::TransferCertificate and\n\t\t\t\t\t\t\t(self.when = null or (not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, doc.startDate)) and\n\t\t\t\t\t\t\t(doc.terminationDate = null or self.processingEndsBy(doc.terminationDate)))))))))\n\t\t\tendif\n}.status' MissingContractForContractPerformance='Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or not(self.hasProcessingReason(ProcessingReason::ContractPerformance))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tself.isContractProvidedBySubject()\n\t\t\tendif\n}.status' ExpiredContract='Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(not(self.hasProcessingReason(ProcessingReason::ContractPerformance)) or self.when = null or self.how = null or self.how.contract = null) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\t(self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::ContractPerformance, Sequence{ProcessingReasonSubtype::PreContractual}) or\n\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, self.how.contract.startDate)))\n\t\t\t\tand\n\t\t\t\t(self.how.contract.terminationDate = null or self.processingEndsBy(self.how.contract.terminationDate))\n\t\t\tendif\n}.status' LegalProvisionIsNeededForLegalObligationPurpose='Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(not(self.hasProcessingReason(ProcessingReason::LegalObligation))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tnot(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::LegalProvision)\n\t\t\tendif\n}.status' ProcessingAfterErasureDate='Tuple {\n\tmessage : String = \'Based on Art5\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or self.when = null or\n\t\t\t\tself.what.actions-&gt;exists(act| act = Action::Collecting) or\n\t\t\t\tself.what.actions-&gt;forAll(act| act = Action::Erasure or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction) or\n\t\t\t\tself.isResearchWithSafeguards()) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tself.what.datas-&gt;forAll(data |\n\t\t\t\t\tlet collectingStatements : Sequence(PolicyStatement) = privacyPolicy.policyStatements-&gt;select(st|\n\t\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose and not(st.what = null) and not(st.when = null) and\n\t\t\t\t\t\tst.what.actions-&gt;exists(act| act = Action::Collecting) and st.what.datas-&gt;exists(d| d = data) and\n\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when))-&gt;asSequence() in\n\t\t\t\t\t\tcollectingStatements-&gt;isEmpty() or\n\t\t\t\t\t\tcollectingStatements-&gt;exists(st| not(privacyPolicy.privacyPolicyHelper.hasDefinedEnd(st.when)) or\n\t\t\t\t\t\t\tself.processingOfDataEndsBy(data, privacyPolicy.privacyPolicyHelper.endOfTime(st.when)))\n\t\t\t\t)\n\t\t\tendif\n}.status' ProcessingOfCriminalConvictionData='Tuple {\n\tmessage : String = \'Based on Art10\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or self.what.actions-&gt;exists(action | action = Action::StopProcessing or action = Action::RestrictProcessing or action = Action::LiftRestriction or action = Action::Erasure) or\n\t\t\t\tnot(self.what.datas-&gt;exists(data| data.privacydata.type = DataType::Judicial))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\t(self.hasProcessingReason(ProcessingReason::PublicInterest) and not(self.how = null) and\n\t\t\t\t\tself.how.documents-&gt;exists(doc| doc.documentType = DocumentType::CourtApproval))\n\t\t\t\tor\n\t\t\t\t(not(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = DocumentType::LegalProvision))\n\t\t\tendif\n}.status' NotForProfitBodyDataShouldNotBeTransferred='Tuple {\n\tmessage : String = \'Based on Art9\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or not(self.hasProcessingReason(ProcessingReason::NotForProfitBodyActivity)) or\n\t\t\t\tnot(self.what.actions-&gt;exists(action| action = Action::Transfer))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet owner : Principal = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().owner in\n\t\t\t\t(not(self.whom = null) and not(owner = null) and owner.equals(self.whom)) or\n\t\t\t\tself.what.datas-&gt;forAll(data| self.hasExplicitConsentFor(data))\n\t\t\tendif\n}.status' CausedByAndDateShouldBeDefinedForRestriction='Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tcausedByShouldBeDefinedForType(Action::RestrictProcessing) and causedByShouldBeDefinedForType(Action::LiftRestriction) and\n\t\t\tdateShouldBeDefinedForType(Action::RestrictProcessing) and dateShouldBeDefinedForType(Action::LiftRestriction)\n}.status' ProcessingDuringRestriction='Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or self.when = null or\n\t\t\t\tself.what.actions-&gt;forAll(act| act = Action::Store or act = Action::Rectification or act = Action::StopProcessing or\n\t\t\t\t\tact = Action::RestrictProcessing or act = Action::LiftRestriction or\n\t\t\t\t\t(act = Action::Erasure and not(self.causedBy = null) and\n\t\t\t\t\t\t(self.causedBy.who = self.whose or self.whose.responsiblePersons-&gt;includes(self.causedBy.who)) and\n\t\t\t\t\t\tself.causedBy.action.oclIsKindOf(ComplaintBasedOnData) and\n\t\t\t\t\t\tself.causedBy.action.oclAsType(ComplaintBasedOnData).type = ComplaintBasedOnDataType::Erasure)) or\n\t\t\t\t(not(self.how = null) and not(self.how.consent = null) and\n\t\t\t\t\t(self.how.consent.providedBy = self.whose or self.whose.responsiblePersons-&gt;includes(self.how.consent.providedBy))) or\n\t\t\t\t(self.hasProcessingReason(ProcessingReason::PublicInterest) and not(self.how = null) and\n\t\t\t\t\tself.how.documents-&gt;exists(doc| doc.documentType = DocumentType::LegalProvision)) or\n\t\t\t\tself.hasProcessingReason(ProcessingReason::LegalClaims)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tprivacyPolicy.policyStatements-&gt;select(restriction|\n\t\t\t\t\tnot(restriction.what = null) and not(restriction.when = null) and not(restriction.causedBy = null) and\n\t\t\t\t\trestriction.what.actions-&gt;exists(act| act = Action::RestrictProcessing) and restriction.whose = self.whose and\n\t\t\t\t\trestriction.what.datas-&gt;exists(d| self.what.datas-&gt;exists(sd| sd.privacydata = d.privacydata)))\n\t\t\t\t-&gt;forAll(restriction|\n\t\t\t\t\tnot(self.what.datas-&gt;exists(sd| restriction.what.datas-&gt;exists(d| d.privacydata = sd.privacydata) and\n\t\t\t\t\t\tnot(self.processingOfDataEndsBy(sd, privacyPolicy.privacyPolicyHelper.endOfTime(restriction.when))))) or\n\t\t\t\t\tprivacyPolicy.policyStatements-&gt;exists(lift|\n\t\t\t\t\t\tnot(lift.what = null) and not(lift.when = null) and lift.what.actions-&gt;exists(act| act = Action::LiftRestriction) and\n\t\t\t\t\t\tlift.causedBy = restriction.causedBy and\n\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, privacyPolicy.privacyPolicyHelper.endOfTime(lift.when)))))\n\t\t\tendif\n}.status' SubjectShouldBeNotifiedBeforeLiftingRestriction='Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or not(self.what.actions-&gt;exists(act| act = Action::LiftRestriction))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tprivacyPolicy.notifications-&gt;exists(notification| notification.type = NotificationType::RestrictionLifted and\n\t\t\t\t\tnotification.causedBy = self and self.informsDataSubject(notification) and not(notification.when = null) and\n\t\t\t\t\t(self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateAfterInterval(self.when, notification.when))))\n\t\t\tendif\n}.status' RestrictionShouldNotBeLiftedBeforeObjectionDecision='Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions-&gt;exists(act| act = Action::LiftRestriction))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tnot(privacyPolicy.allComplaints-&gt;exists(c| c.action.oclIsKindOf(ComplaintBasedOnAction) and\n\t\t\t\t\tlet objection : ComplaintBasedOnAction = c.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\t\t\tobjection.type = ComplaintBasedOnActionType::Objection and\n\t\t\t\t\t\tnot(objection.statement = null) and objection.statement.whose = self.whose and not(objection.statement.what = null) and\n\t\t\t\t\t\tobjection.statement.what.datas-&gt;exists(d| self.what.datas-&gt;exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t\t(self.when = null or c.when = null or not(c.when &gt; privacyPolicy.privacyPolicyHelper.endOfTime(self.when))) and\n\t\t\t\t\t\tnot(not(objection.denialReason = null) and\n\t\t\t\t\t\t\t(self.when = null or not(objection.denialReason.when &gt; privacyPolicy.privacyPolicyHelper.endOfTime(self.when)))) and\n\t\t\t\t\t\tnot(privacyPolicy.policyStatements-&gt;exists(stop| not(stop.what = null) and\n\t\t\t\t\t\t\tstop.what.actions-&gt;exists(a| a = Action::StopProcessing) and stop.causedBy = c and\n\t\t\t\t\t\t\t(self.when = null or stop.when = null or\n\t\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(stop.when, privacyPolicy.privacyPolicyHelper.endOfTime(self.when))))))))\n\t\t\tendif\n}.status' DateShouldBeDefinedForCollectingAction='Tuple {\n\tmessage : String = \'Date should be defined\',\n\tstatus : Boolean = \n\t\t\tdateShouldBeDefinedForType(Action::Collecting)\n}.status' RecipientsShouldBeNotifiedAboutExecutedErasure='Tuple {\n\tmessage : String = \'Based on Art19\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions-&gt;exists(act| act = Action::Erasure))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tprivacyPolicy.policyStatements-&gt;select(tr| not(tr.what = null) and\n\t\t\t\t\ttr.what.actions-&gt;exists(act| act = Action::Transfer) and\n\t\t\t\t\tnot(tr.whose = null) and tr.whose = self.whose and not(tr.whom = null) and\n\t\t\t\t\ttr.what.datas-&gt;exists(d| self.what.datas-&gt;exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t(tr.when = null or self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateBeforeInterval(tr.when, privacyPolicy.privacyPolicyHelper.endOfTime(self.when)))))\n\t\t\t\t-&gt;forAll(tr| privacyPolicy.notifications-&gt;exists(notification| notification.causedBy = self and\n\t\t\t\t\tnotification.type = NotificationType::ExecutedErasure and notification.receivers-&gt;includes(tr.whom)))\n\t\t\tendif\n}.status' RecipientsShouldBeNotifiedAboutExecutedRectification='Tuple {\n\tmessage : String = \'Based on Art19\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions-&gt;exists(act| act = Action::Rectification))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tprivacyPolicy.policyStatements-&gt;select(tr| not(tr.what = null) and\n\t\t\t\t\ttr.what.actions-&gt;exists(act| act = Action::Transfer) and\n\t\t\t\t\tnot(tr.whose = null) and tr.whose = self.whose and not(tr.whom = null) and\n\t\t\t\t\ttr.what.datas-&gt;exists(d| self.what.datas-&gt;exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t(tr.when = null or self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateBeforeInterval(tr.when, privacyPolicy.privacyPolicyHelper.endOfTime(self.when)))))\n\t\t\t\t-&gt;forAll(tr| privacyPolicy.notifications-&gt;exists(notification| notification.causedBy = self and\n\t\t\t\t\tnotification.type = NotificationType::ExecutedRectification and notification.receivers-&gt;includes(tr.whom)))\n\t\t\tendif\n}.status' MissingContractWithProcessor='Tuple {\n\tmessage : String = \'Based on Art28\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or self.what.providers-&gt;isEmpty()) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\tself.what.providers-&gt;forAll(p| privacyPolicy.allContracts-&gt;exists(contract| contract.provider = p and\n\t\t\t\t\t(self.when = null or (not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, contract.startDate)) and\n\t\t\t\t\t(contract.terminationDate = null or self.processingEndsBy(contract.terminationDate))))))\n\t\t\tendif\n}.status'"
 * @generated
 */
public interface PolicyStatement extends NotificationInfo {
	/**
	 * Returns the value of the '<em><b>When</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>When</em>' containment reference.
	 * @see #setWhen(AbstractTime)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_When()
	 * @model containment="true"
	 *        extendedMetaData="name='when'"
	 * @generated
	 */
	AbstractTime getWhen();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWhen <em>When</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>When</em>' containment reference.
	 * @see #getWhen()
	 * @generated
	 */
	void setWhen(AbstractTime value);

	/**
	 * Returns the value of the '<em><b>Who</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Who</em>' reference.
	 * @see #setWho(Principal)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_Who()
	 * @model required="true"
	 * @generated
	 */
	Principal getWho();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWho <em>Who</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Who</em>' reference.
	 * @see #getWho()
	 * @generated
	 */
	void setWho(Principal value);

	/**
	 * Returns the value of the '<em><b>Why</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Why</em>' containment reference.
	 * @see #setWhy(Purpose)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_Why()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Purpose getWhy();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWhy <em>Why</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Why</em>' containment reference.
	 * @see #getWhy()
	 * @generated
	 */
	void setWhy(Purpose value);

	/**
	 * Returns the value of the '<em><b>What</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>What</em>' containment reference.
	 * @see #setWhat(What)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_What()
	 * @model containment="true" required="true"
	 * @generated
	 */
	What getWhat();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWhat <em>What</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>What</em>' containment reference.
	 * @see #getWhat()
	 * @generated
	 */
	void setWhat(What value);

	/**
	 * Returns the value of the '<em><b>How</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>How</em>' containment reference.
	 * @see #setHow(How)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_How()
	 * @model containment="true"
	 * @generated
	 */
	How getHow();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getHow <em>How</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>How</em>' containment reference.
	 * @see #getHow()
	 * @generated
	 */
	void setHow(How value);

	/**
	 * Returns the value of the '<em><b>Whose</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Whose</em>' reference.
	 * @see #setWhose(Principal)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_Whose()
	 * @model
	 * @generated
	 */
	Principal getWhose();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWhose <em>Whose</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Whose</em>' reference.
	 * @see #getWhose()
	 * @generated
	 */
	void setWhose(Principal value);

	/**
	 * Returns the value of the '<em><b>Whom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Whom</em>' reference.
	 * @see #setWhom(Principal)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_Whom()
	 * @model
	 * @generated
	 */
	Principal getWhom();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWhom <em>Whom</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Whom</em>' reference.
	 * @see #getWhom()
	 * @generated
	 */
	void setWhom(Principal value);

	/**
	 * Returns the value of the '<em><b>Where</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Where</em>' containment reference.
	 * @see #setWhere(Where)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_Where()
	 * @model containment="true"
	 * @generated
	 */
	Where getWhere();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getWhere <em>Where</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Where</em>' containment reference.
	 * @see #getWhere()
	 * @generated
	 */
	void setWhere(Where value);

	/**
	 * Returns the value of the '<em><b>Caused By</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Caused By</em>' reference.
	 * @see #setCausedBy(Complaint)
	 * @see privacyModel.PrivacyModelPackage#getPolicyStatement_CausedBy()
	 * @model
	 * @generated
	 */
	Complaint getCausedBy();

	/**
	 * Sets the value of the '{@link privacyModel.PolicyStatement#getCausedBy <em>Caused By</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Caused By</em>' reference.
	 * @see #getCausedBy()
	 * @generated
	 */
	void setCausedBy(Complaint value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" actionTypeRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(self.what = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tif(self.what.actions-&gt;exists(act| act = actionType)) then\n\t\t\t\t\t\t\tnot(self.when = null)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean dateShouldBeDefinedForType(Action actionType);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" actionTypeRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(self.what = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tif(self.what.actions-&gt;exists(act| act = actionType)) then\n\t\t\t\t\t\t\tnot(self.causedBy = null)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean causedByShouldBeDefinedForType(Action actionType);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" documentTypeRequired="true" processingReasonRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(self.what = null or self.why = null or self.what.actions-&gt;exists(act| act = Action::Collecting)) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse if(self.hasProcessingReason(processingReason)) then\n\t\t\t\t\t\tnot(self.how = null) and self.how.documents-&gt;exists(doc| doc.documentType = documentType)\n\t\t\t\t\telse\n\t\t\t\t\t\ttrue\n\t\t\t\t\tendif\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean documentIsNeededForPurpose(DocumentType documentType, ProcessingReason processingReason);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" processingReasonRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tnot(self.why = null) and self.why.allPurposes()-&gt;exists(p| p.processingReason = processingReason)'"
	 * @generated
	 */
	boolean hasProcessingReason(ProcessingReason processingReason);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model kind="operation" required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(self.whose = null or self.how = null or self.how.contract = null) then\n\t\t\t\t\t\tfalse\n\t\t\t\t\telse if(self.whose.type = PrincipalType::NaturalPerson and self.whose.age &lt; PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\t\t\tself.whose.responsiblePersons-&gt;exists(person| self.how.contract.providedBy = person)\n\t\t\t\t\telse\n\t\t\t\t\t\tself.how.contract.providedBy = self.whose or self.whose.responsiblePersons-&gt;exists(person| self.how.contract.providedBy = person)\n\t\t\t\t\tendif\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean isContractProvidedBySubject();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" dataRequired="true" dateRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(self.when = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\t\t\tif(self.when.oclIsKindOf(TimeStatement) and\n\t\t\t\t\t\t\t(self.when.oclAsType(TimeStatement).preposition = TimePreposition::from or self.when.oclAsType(TimeStatement).preposition = TimePreposition::after)) then\n\t\t\t\t\t\t\t(not(self.what = null) and self.what.actions-&gt;exists(act| act = Action::Collecting)) or\n\t\t\t\t\t\t\tprivacyPolicy.policyStatements-&gt;exists(stop| not(stop.whose = null) and stop.whose = self.whose and\n\t\t\t\t\t\t\t\tnot(stop.what = null) and not(stop.when = null) and\n\t\t\t\t\t\t\t\tstop.what.actions-&gt;exists(act| act = Action::StopProcessing or act = Action::Erasure) and\n\t\t\t\t\t\t\t\tstop.what.datas-&gt;exists(d| d = data) and\n\t\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.doesIntervalStartBeforeInterval(self.when, stop.when) and\n\t\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(stop.when, date)))\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(self.when, date))\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean processingOfDataEndsBy(SharedPrivacyData data, Date date);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" dateRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(self.what = null or self.what.datas-&gt;isEmpty()) then\n\t\t\t\t\t\tself.when = null or not(PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().privacyPolicyHelper.doesTimeEndAfterDate(self.when, date))\n\t\t\t\t\telse\n\t\t\t\t\t\tself.what.datas-&gt;forAll(data| self.processingOfDataEndsBy(data, date))\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean processingEndsBy(Date date);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" dataRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tif(not(self.how = null) and not(self.how.consent = null) and self.how.consent.type = ConsentType::Explicit) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse if(self.whose = null or self.what = null or self.when = null or self.why = null or\n\t\t\t\t\t\tself.what.actions-&gt;exists(act| act = Action::Collecting)) then\n\t\t\t\t\t\tfalse\n\t\t\t\t\telse\n\t\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\t\t\tlet lawfulBases : Sequence(ProcessingReason) = Sequence{ProcessingReason::PublicInterest, ProcessingReason::LegitimateInterests,\n\t\t\t\t\t\t\tProcessingReason::ProtectTheVitalInterestsOfTheDataSubject, ProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\t\t\t\tprivacyPolicy.policyStatements-&gt;exists(st| not(st.whose = null) and st.whose = self.whose and\n\t\t\t\t\t\t\tnot(st.what = null) and not(st.when = null) and not(st.why = null) and\n\t\t\t\t\t\t\tst.what.actions-&gt;exists(act| act = Action::Collecting) and st.what.datas-&gt;exists(d| d = data) and\n\t\t\t\t\t\t\tnot(st.how = null) and not(st.how.consent = null) and st.how.consent.type = ConsentType::Explicit and\n\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when) and\n\t\t\t\t\t\t\tself.why.allPurposes()-&gt;forAll(p| lawfulBases-&gt;includes(p.processingReason) or st.why.isValid(p)))\n\t\t\t\t\tendif\n\t\t\t\t\tendif'"
	 * @generated
	 */
	boolean hasExplicitConsentFor(SharedPrivacyData data);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" notificationRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tself.whose = null or notification.receivers-&gt;exists(r| r = self.whose or self.whose.responsiblePersons-&gt;includes(r))'"
	 * @generated
	 */
	boolean informsDataSubject(Notification notification);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" dataRequired="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first() in\n\t\t\t\t\tlet consentOfSubject : Boolean = not(self.how = null) and not(self.how.consent = null) and\n\t\t\t\t\t\tif(self.whose.type = PrincipalType::NaturalPerson and self.whose.age &lt; privacyPolicy.privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\t\t\t\tself.whose.responsiblePersons-&gt;exists(person| self.how.consent.providedBy = person)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tself.how.consent.providedBy = self.whose or self.whose.responsiblePersons-&gt;exists(person| self.how.consent.providedBy = person)\n\t\t\t\t\t\tendif in\n\t\t\t\t\tconsentOfSubject or self.isContractProvidedBySubject() or\n\t\t\t\t\t(not(self.when = null) and\n\t\t\t\t\tprivacyPolicy.policyStatements-&gt;exists(st| not(st.whose = null) and st.whose = self.whose and\n\t\t\t\t\t\tnot(st.what = null) and not(st.when = null) and\n\t\t\t\t\t\tst.what.actions-&gt;exists(act| act = Action::Collecting) and st.what.datas-&gt;exists(d| d = data) and\n\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when) and\n\t\t\t\t\t\t((not(st.how = null) and not(st.how.consent = null)) or st.isContractProvidedBySubject())))'"
	 * @generated
	 */
	boolean isBasedOnConsentOrContract(SharedPrivacyData data);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model kind="operation" required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\t\t\t(not(self.what = null) and self.what.actions-&gt;exists(act| act = Action::Transfer) and\n\t\t\t\t\tnot(self.where = null) and not(self.where.destination = null) and\n\t\t\t\t\tnot(PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().privacyPolicyHelper.isInEEA(self.where.destination)) and\n\t\t\t\t\tnot(not(self.whom = null) and\n\t\t\t\t\t\t((not(self.whose = null) and (self.whom = self.whose or self.whose.responsiblePersons-&gt;includes(self.whom))) or\n\t\t\t\t\t\t(self.whom.type = PrincipalType::NaturalPerson and\n\t\t\t\t\t\t\t(let owner : Principal = PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().owner in not(owner = null) and owner.equals(self.whom))))))\n\t\t\t\t\tor self.usesProviderOutsideEEA()'"
	 * @generated
	 */
	boolean isTransferToThirdCountry();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model kind="operation" required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='(self.hasProcessingReason(ProcessingReason::Research) or self.hasProcessingReason(ProcessingReason::StatisticalPurposes)) and\n\t\t\t\tnot(self.what = null) and self.what.datas-&gt;forAll(data| data.additionalProtectionControls-&gt;notEmpty())'"
	 * @generated
	 */
	boolean isResearchWithSafeguards();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='not(self.what = null) and self.what.providers-&gt;exists(p| not(p.located = null) and\n\t\t\t\tnot(PrivacyPolicy.allInstances()-&gt;asSequence()-&gt;first().privacyPolicyHelper.isInEEA(p.located)))'"
	 * @generated
	 */
	boolean usesProviderOutsideEEA();

} // PolicyStatement
