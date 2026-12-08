/**
 */
package privacyModel.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import privacyModel.AbstractComplaint;
import privacyModel.AbstractComplaintAction;
import privacyModel.AbstractPaper;
import privacyModel.AbstractTime;
import privacyModel.Action;
import privacyModel.Complaint;
import privacyModel.ComplaintBasedOnAction;
import privacyModel.ComplaintBasedOnActionType;
import privacyModel.ComplaintBasedOnData;
import privacyModel.ComplaintBasedOnDataType;
import privacyModel.ComplaintStatus;
import privacyModel.ConfigurationManager;
import privacyModel.Consent;
import privacyModel.ConsentFormat;
import privacyModel.ConsentType;
import privacyModel.Contract;
import privacyModel.DataOrigin;
import privacyModel.DataType;
import privacyModel.Denial;
import privacyModel.Document;
import privacyModel.DocumentType;
import privacyModel.How;
import privacyModel.Location;
import privacyModel.LocationType;
import privacyModel.NamedElement;
import privacyModel.Notification;
import privacyModel.NotificationInfo;
import privacyModel.NotificationType;
import privacyModel.PolicyStatement;
import privacyModel.Principal;
import privacyModel.PrincipalScope;
import privacyModel.PrincipalType;
import privacyModel.PrivacyData;
import privacyModel.PrivacyModelFactory;
import privacyModel.PrivacyModelPackage;
import privacyModel.PrivacyPolicy;
import privacyModel.PrivacyPolicyHelper;
import privacyModel.ProcessingReason;
import privacyModel.ProcessingReasonSubtype;
import privacyModel.Provider;
import privacyModel.Purpose;
import privacyModel.Service;
import privacyModel.SharedPrivacyData;
import privacyModel.TimeInterval;
import privacyModel.TimePreposition;
import privacyModel.TimeStatement;
import privacyModel.What;
import privacyModel.Where;
import privacyModel.Withdraw;

import privacyModel.util.PrivacyModelValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class PrivacyModelPackageImpl extends EPackageImpl implements PrivacyModelPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass namedElementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass privacyPolicyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass policyStatementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass privacyDataEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass serviceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass providerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass principalEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass locationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractTimeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timeIntervalEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timeStatementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass purposeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass whatEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass howEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass consentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass contractEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass configurationManagerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass complaintEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass privacyPolicyHelperEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass whereEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass documentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractPaperEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractComplaintActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass withdrawEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass complaintBasedOnDataEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sharedPrivacyDataEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass denialEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass notificationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass notificationInfoEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractComplaintEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass complaintBasedOnActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum dataOriginEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum dataTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum documentTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum timePrepositionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum principalTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum principalScopeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum actionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum locationTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum processingReasonEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum processingReasonSubtypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum consentFormatEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum consentTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum complaintBasedOnActionTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum complaintBasedOnDataTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum notificationTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum complaintStatusEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see privacyModel.PrivacyModelPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private PrivacyModelPackageImpl() {
		super(eNS_URI, PrivacyModelFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link PrivacyModelPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static PrivacyModelPackage init() {
		if (isInited)
			return (PrivacyModelPackage) EPackage.Registry.INSTANCE.getEPackage(PrivacyModelPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredPrivacyModelPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		PrivacyModelPackageImpl thePrivacyModelPackage = registeredPrivacyModelPackage instanceof PrivacyModelPackageImpl
				? (PrivacyModelPackageImpl) registeredPrivacyModelPackage
				: new PrivacyModelPackageImpl();

		isInited = true;

		// Create package meta-data objects
		thePrivacyModelPackage.createPackageContents();

		// Initialize created meta-data
		thePrivacyModelPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(thePrivacyModelPackage, new EValidator.Descriptor() {
			public EValidator getEValidator() {
				return PrivacyModelValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		thePrivacyModelPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(PrivacyModelPackage.eNS_URI, thePrivacyModelPackage);
		return thePrivacyModelPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNamedElement() {
		return namedElementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNamedElement_Name() {
		return (EAttribute) namedElementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPrivacyPolicy() {
		return privacyPolicyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_PolicyStatements() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_Owner() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllPrincipals() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_Locations() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPrivacyPolicy_DefaultProtectionControls() {
		return (EAttribute) privacyPolicyEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllServices() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllProviders() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_ConfigurationManager() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllDatas() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllComplaints() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_PrivacyPolicyHelper() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllDenials() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllConsents() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllContracts() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(13);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllDocuments() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(14);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_Notifications() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(15);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrivacyPolicy_AllSharedPrivacyData() {
		return (EReference) privacyPolicyEClass.getEStructuralFeatures().get(16);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPolicyStatement() {
		return policyStatementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_When() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_Who() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_Why() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_What() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_How() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_Whose() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_Whom() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_Where() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPolicyStatement_CausedBy() {
		return (EReference) policyStatementEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__DateShouldBeDefinedForType__Action() {
		return policyStatementEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__CausedByShouldBeDefinedForType__Action() {
		return policyStatementEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__DocumentIsNeededForPurpose__DocumentType_ProcessingReason() {
		return policyStatementEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__HasProcessingReason__ProcessingReason() {
		return policyStatementEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__IsContractProvidedBySubject() {
		return policyStatementEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__ProcessingOfDataEndsBy__SharedPrivacyData_Date() {
		return policyStatementEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__ProcessingEndsBy__Date() {
		return policyStatementEClass.getEOperations().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__HasExplicitConsentFor__SharedPrivacyData() {
		return policyStatementEClass.getEOperations().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__InformsDataSubject__Notification() {
		return policyStatementEClass.getEOperations().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__IsBasedOnConsentOrContract__SharedPrivacyData() {
		return policyStatementEClass.getEOperations().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__IsTransferToThirdCountry() {
		return policyStatementEClass.getEOperations().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__IsResearchWithSafeguards() {
		return policyStatementEClass.getEOperations().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPolicyStatement__UsesProviderOutsideEEA() {
		return policyStatementEClass.getEOperations().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPrivacyData() {
		return privacyDataEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPrivacyData_Type() {
		return (EAttribute) privacyDataEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getService() {
		return serviceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getService_Subservices() {
		return (EReference) serviceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getProvider() {
		return providerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getProvider_Provide() {
		return (EReference) providerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getProvider_Located() {
		return (EReference) providerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPrincipal() {
		return principalEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrincipal_SubPrincipals() {
		return (EReference) principalEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPrincipal_Type() {
		return (EAttribute) principalEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPrincipal_Scope() {
		return (EAttribute) principalEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrincipal_ResponsiblePersons() {
		return (EReference) principalEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPrincipal_Inhabits() {
		return (EReference) principalEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPrincipal_Birthdate() {
		return (EAttribute) principalEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPrincipal_Age() {
		return (EAttribute) principalEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrincipal__Equals__Principal() {
		return principalEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLocation() {
		return locationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLocation_IsEUMember() {
		return (EAttribute) locationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLocation_Type() {
		return (EAttribute) locationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getLocation_SubLocations() {
		return (EReference) locationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLocation_LegalAgeLimit() {
		return (EAttribute) locationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getLocation__Equals__Location() {
		return locationEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractTime() {
		return abstractTimeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTimeInterval() {
		return timeIntervalEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTimeInterval_Start() {
		return (EReference) timeIntervalEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTimeInterval_End() {
		return (EReference) timeIntervalEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTimeInterval__IsTypeDefinedWithOtherType__TimePreposition_TimePreposition() {
		return timeIntervalEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTimeInterval__IsTypeForbidden__TimePreposition() {
		return timeIntervalEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTimeInterval__IsValid__TimePreposition_TimePreposition() {
		return timeIntervalEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTimeStatement() {
		return timeStatementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTimeStatement_Preposition() {
		return (EAttribute) timeStatementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTimeStatement_DateTime() {
		return (EAttribute) timeStatementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPurpose() {
		return purposeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPurpose_ProcessingReason() {
		return (EAttribute) purposeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPurpose_ProcessingReasonSubtype() {
		return (EAttribute) purposeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPurpose_SubPurposes() {
		return (EReference) purposeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPurpose_Details() {
		return (EAttribute) purposeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPurpose__IsValid__Purpose() {
		return purposeEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPurpose__IsSubPurposeValid__ProcessingReason_EList() {
		return purposeEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPurpose__ContainsAllowedPurposeReasonAndSubreason__ProcessingReason_EList() {
		return purposeEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPurpose__AllPurposes() {
		return purposeEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWhat() {
		return whatEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getWhat_Actions() {
		return (EAttribute) whatEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWhat_Providers() {
		return (EReference) whatEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWhat_Datas() {
		return (EReference) whatEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getHow() {
		return howEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getHow_Documents() {
		return (EReference) howEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getHow_Consent() {
		return (EReference) howEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getHow_Contract() {
		return (EReference) howEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getConsent() {
		return consentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConsent_Format() {
		return (EAttribute) consentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConsent_Type() {
		return (EAttribute) consentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getContract() {
		return contractEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getContract_Provider() {
		return (EReference) contractEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getContract_Documents() {
		return (EReference) contractEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getConfigurationManager() {
		return configurationManagerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConfigurationManager_DataSources() {
		return (EAttribute) configurationManagerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConfigurationManager_ProtectionControlMethods() {
		return (EAttribute) configurationManagerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getComplaint() {
		return complaintEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getComplaint_Who() {
		return (EReference) complaintEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getComplaint_When() {
		return (EAttribute) complaintEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getComplaint_Reason() {
		return (EAttribute) complaintEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getComplaint_ResponseDeadline() {
		return (EAttribute) complaintEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getComplaint_Action() {
		return (EReference) complaintEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getComplaint__DoesPolicyStatementExists__Action_ComplaintBasedOnDataType() {
		return complaintEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPrivacyPolicyHelper() {
		return privacyPolicyHelperEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__IsPolicyControlValid__String() {
		return privacyPolicyHelperEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__IsDataSourceValid__String() {
		return privacyPolicyHelperEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__AreIntervalsOverlap__AbstractTime_AbstractTime() {
		return privacyPolicyHelperEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__AreDatesOverlap__AbstractTime_Date() {
		return privacyPolicyHelperEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__DoesIntervalStartBeforeInterval__AbstractTime_AbstractTime() {
		return privacyPolicyHelperEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__IsDateBeforeInterval__AbstractTime_Date() {
		return privacyPolicyHelperEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__IsDateAfterInterval__AbstractTime_Date() {
		return privacyPolicyHelperEClass.getEOperations().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__DoesTimeEndAfterDate__AbstractTime_Date() {
		return privacyPolicyHelperEClass.getEOperations().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__DoesTimeStartBeforeDate__AbstractTime_Date() {
		return privacyPolicyHelperEClass.getEOperations().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__HasDefinedEnd__AbstractTime() {
		return privacyPolicyHelperEClass.getEOperations().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__EndOfTime__AbstractTime() {
		return privacyPolicyHelperEClass.getEOperations().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__IsDateInInterval__AbstractTime_Date() {
		return privacyPolicyHelperEClass.getEOperations().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__LegalAgeLimitFor__Principal() {
		return privacyPolicyHelperEClass.getEOperations().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getPrivacyPolicyHelper__IsInEEA__Location() {
		return privacyPolicyHelperEClass.getEOperations().get(13);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWhere() {
		return whereEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWhere_Source() {
		return (EReference) whereEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWhere_Destination() {
		return (EReference) whereEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWhere__Equals__Where() {
		return whereEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDocument() {
		return documentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDocument_DocumentType() {
		return (EAttribute) documentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractPaper() {
		return abstractPaperEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractPaper_ProvidedBy() {
		return (EReference) abstractPaperEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractPaper_TerminationExplanation() {
		return (EAttribute) abstractPaperEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractPaper_StartDate() {
		return (EAttribute) abstractPaperEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractPaper_TerminationDate() {
		return (EAttribute) abstractPaperEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractPaper_Location() {
		return (EAttribute) abstractPaperEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractPaper_Description() {
		return (EAttribute) abstractPaperEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractComplaintAction() {
		return abstractComplaintActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWithdraw() {
		return withdrawEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWithdraw_Subject() {
		return (EReference) withdrawEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getComplaintBasedOnData() {
		return complaintBasedOnDataEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getComplaintBasedOnData_Subject() {
		return (EReference) complaintBasedOnDataEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getComplaintBasedOnData_Type() {
		return (EAttribute) complaintBasedOnDataEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSharedPrivacyData() {
		return sharedPrivacyDataEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSharedPrivacyData_AdditionalProtectionControls() {
		return (EAttribute) sharedPrivacyDataEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getSharedPrivacyData_Privacydata() {
		return (EReference) sharedPrivacyDataEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSharedPrivacyData_Origin() {
		return (EAttribute) sharedPrivacyDataEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSharedPrivacyData_DataSource() {
		return (EAttribute) sharedPrivacyDataEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDenial() {
		return denialEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDenial_When() {
		return (EAttribute) denialEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDenial_ApprovedBy() {
		return (EReference) denialEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDenial_Reason() {
		return (EAttribute) denialEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDenial_BasedOnStatements() {
		return (EReference) denialEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNotification() {
		return notificationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNotification_Type() {
		return (EAttribute) notificationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNotification_Notifiers() {
		return (EReference) notificationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNotification_Receivers() {
		return (EReference) notificationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNotification_CausedBy() {
		return (EReference) notificationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNotification_When() {
		return (EAttribute) notificationEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNotificationInfo() {
		return notificationInfoEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractComplaint() {
		return abstractComplaintEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractComplaint_Status() {
		return (EAttribute) abstractComplaintEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractComplaint_DenialReason() {
		return (EReference) abstractComplaintEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getComplaintBasedOnAction() {
		return complaintBasedOnActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getComplaintBasedOnAction_Statement() {
		return (EReference) complaintBasedOnActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getComplaintBasedOnAction_Type() {
		return (EAttribute) complaintBasedOnActionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getDataOrigin() {
		return dataOriginEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getDataType() {
		return dataTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getDocumentType() {
		return documentTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getTimePreposition() {
		return timePrepositionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getPrincipalType() {
		return principalTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getPrincipalScope() {
		return principalScopeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getAction() {
		return actionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getLocationType() {
		return locationTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getProcessingReason() {
		return processingReasonEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getProcessingReasonSubtype() {
		return processingReasonSubtypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getConsentFormat() {
		return consentFormatEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getConsentType() {
		return consentTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getComplaintBasedOnActionType() {
		return complaintBasedOnActionTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getComplaintBasedOnDataType() {
		return complaintBasedOnDataTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getNotificationType() {
		return notificationTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getComplaintStatus() {
		return complaintStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PrivacyModelFactory getPrivacyModelFactory() {
		return (PrivacyModelFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		namedElementEClass = createEClass(NAMED_ELEMENT);
		createEAttribute(namedElementEClass, NAMED_ELEMENT__NAME);

		privacyPolicyEClass = createEClass(PRIVACY_POLICY);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__POLICY_STATEMENTS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__OWNER);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_PRINCIPALS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__LOCATIONS);
		createEAttribute(privacyPolicyEClass, PRIVACY_POLICY__DEFAULT_PROTECTION_CONTROLS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_SERVICES);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_PROVIDERS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__CONFIGURATION_MANAGER);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_DATAS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_COMPLAINTS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__PRIVACY_POLICY_HELPER);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_DENIALS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_CONSENTS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_CONTRACTS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_DOCUMENTS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__NOTIFICATIONS);
		createEReference(privacyPolicyEClass, PRIVACY_POLICY__ALL_SHARED_PRIVACY_DATA);

		policyStatementEClass = createEClass(POLICY_STATEMENT);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHEN);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHO);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHY);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHAT);
		createEReference(policyStatementEClass, POLICY_STATEMENT__HOW);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHOSE);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHOM);
		createEReference(policyStatementEClass, POLICY_STATEMENT__WHERE);
		createEReference(policyStatementEClass, POLICY_STATEMENT__CAUSED_BY);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___DATE_SHOULD_BE_DEFINED_FOR_TYPE__ACTION);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___CAUSED_BY_SHOULD_BE_DEFINED_FOR_TYPE__ACTION);
		createEOperation(policyStatementEClass,
				POLICY_STATEMENT___DOCUMENT_IS_NEEDED_FOR_PURPOSE__DOCUMENTTYPE_PROCESSINGREASON);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___HAS_PROCESSING_REASON__PROCESSINGREASON);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___IS_CONTRACT_PROVIDED_BY_SUBJECT);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___PROCESSING_OF_DATA_ENDS_BY__SHAREDPRIVACYDATA_DATE);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___PROCESSING_ENDS_BY__DATE);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___HAS_EXPLICIT_CONSENT_FOR__SHAREDPRIVACYDATA);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___INFORMS_DATA_SUBJECT__NOTIFICATION);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___IS_BASED_ON_CONSENT_OR_CONTRACT__SHAREDPRIVACYDATA);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___IS_TRANSFER_TO_THIRD_COUNTRY);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___IS_RESEARCH_WITH_SAFEGUARDS);
		createEOperation(policyStatementEClass, POLICY_STATEMENT___USES_PROVIDER_OUTSIDE_EEA);

		privacyDataEClass = createEClass(PRIVACY_DATA);
		createEAttribute(privacyDataEClass, PRIVACY_DATA__TYPE);

		serviceEClass = createEClass(SERVICE);
		createEReference(serviceEClass, SERVICE__SUBSERVICES);

		providerEClass = createEClass(PROVIDER);
		createEReference(providerEClass, PROVIDER__PROVIDE);
		createEReference(providerEClass, PROVIDER__LOCATED);

		principalEClass = createEClass(PRINCIPAL);
		createEReference(principalEClass, PRINCIPAL__SUB_PRINCIPALS);
		createEAttribute(principalEClass, PRINCIPAL__TYPE);
		createEAttribute(principalEClass, PRINCIPAL__SCOPE);
		createEReference(principalEClass, PRINCIPAL__RESPONSIBLE_PERSONS);
		createEReference(principalEClass, PRINCIPAL__INHABITS);
		createEAttribute(principalEClass, PRINCIPAL__BIRTHDATE);
		createEAttribute(principalEClass, PRINCIPAL__AGE);
		createEOperation(principalEClass, PRINCIPAL___EQUALS__PRINCIPAL);

		locationEClass = createEClass(LOCATION);
		createEAttribute(locationEClass, LOCATION__IS_EU_MEMBER);
		createEAttribute(locationEClass, LOCATION__TYPE);
		createEReference(locationEClass, LOCATION__SUB_LOCATIONS);
		createEAttribute(locationEClass, LOCATION__LEGAL_AGE_LIMIT);
		createEOperation(locationEClass, LOCATION___EQUALS__LOCATION);

		abstractTimeEClass = createEClass(ABSTRACT_TIME);

		timeIntervalEClass = createEClass(TIME_INTERVAL);
		createEReference(timeIntervalEClass, TIME_INTERVAL__START);
		createEReference(timeIntervalEClass, TIME_INTERVAL__END);
		createEOperation(timeIntervalEClass,
				TIME_INTERVAL___IS_TYPE_DEFINED_WITH_OTHER_TYPE__TIMEPREPOSITION_TIMEPREPOSITION);
		createEOperation(timeIntervalEClass, TIME_INTERVAL___IS_TYPE_FORBIDDEN__TIMEPREPOSITION);
		createEOperation(timeIntervalEClass, TIME_INTERVAL___IS_VALID__TIMEPREPOSITION_TIMEPREPOSITION);

		timeStatementEClass = createEClass(TIME_STATEMENT);
		createEAttribute(timeStatementEClass, TIME_STATEMENT__PREPOSITION);
		createEAttribute(timeStatementEClass, TIME_STATEMENT__DATE_TIME);

		purposeEClass = createEClass(PURPOSE);
		createEAttribute(purposeEClass, PURPOSE__PROCESSING_REASON);
		createEAttribute(purposeEClass, PURPOSE__PROCESSING_REASON_SUBTYPE);
		createEReference(purposeEClass, PURPOSE__SUB_PURPOSES);
		createEAttribute(purposeEClass, PURPOSE__DETAILS);
		createEOperation(purposeEClass, PURPOSE___IS_VALID__PURPOSE);
		createEOperation(purposeEClass, PURPOSE___IS_SUB_PURPOSE_VALID__PROCESSINGREASON_ELIST);
		createEOperation(purposeEClass,
				PURPOSE___CONTAINS_ALLOWED_PURPOSE_REASON_AND_SUBREASON__PROCESSINGREASON_ELIST);
		createEOperation(purposeEClass, PURPOSE___ALL_PURPOSES);

		whatEClass = createEClass(WHAT);
		createEAttribute(whatEClass, WHAT__ACTIONS);
		createEReference(whatEClass, WHAT__PROVIDERS);
		createEReference(whatEClass, WHAT__DATAS);

		howEClass = createEClass(HOW);
		createEReference(howEClass, HOW__DOCUMENTS);
		createEReference(howEClass, HOW__CONSENT);
		createEReference(howEClass, HOW__CONTRACT);

		consentEClass = createEClass(CONSENT);
		createEAttribute(consentEClass, CONSENT__FORMAT);
		createEAttribute(consentEClass, CONSENT__TYPE);

		contractEClass = createEClass(CONTRACT);
		createEReference(contractEClass, CONTRACT__PROVIDER);
		createEReference(contractEClass, CONTRACT__DOCUMENTS);

		configurationManagerEClass = createEClass(CONFIGURATION_MANAGER);
		createEAttribute(configurationManagerEClass, CONFIGURATION_MANAGER__DATA_SOURCES);
		createEAttribute(configurationManagerEClass, CONFIGURATION_MANAGER__PROTECTION_CONTROL_METHODS);

		complaintEClass = createEClass(COMPLAINT);
		createEReference(complaintEClass, COMPLAINT__WHO);
		createEAttribute(complaintEClass, COMPLAINT__WHEN);
		createEAttribute(complaintEClass, COMPLAINT__REASON);
		createEAttribute(complaintEClass, COMPLAINT__RESPONSE_DEADLINE);
		createEReference(complaintEClass, COMPLAINT__ACTION);
		createEOperation(complaintEClass, COMPLAINT___DOES_POLICY_STATEMENT_EXISTS__ACTION_COMPLAINTBASEDONDATATYPE);

		privacyPolicyHelperEClass = createEClass(PRIVACY_POLICY_HELPER);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___IS_POLICY_CONTROL_VALID__STRING);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___IS_DATA_SOURCE_VALID__STRING);
		createEOperation(privacyPolicyHelperEClass,
				PRIVACY_POLICY_HELPER___ARE_INTERVALS_OVERLAP__ABSTRACTTIME_ABSTRACTTIME);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___ARE_DATES_OVERLAP__ABSTRACTTIME_DATE);
		createEOperation(privacyPolicyHelperEClass,
				PRIVACY_POLICY_HELPER___DOES_INTERVAL_START_BEFORE_INTERVAL__ABSTRACTTIME_ABSTRACTTIME);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___IS_DATE_BEFORE_INTERVAL__ABSTRACTTIME_DATE);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___IS_DATE_AFTER_INTERVAL__ABSTRACTTIME_DATE);
		createEOperation(privacyPolicyHelperEClass,
				PRIVACY_POLICY_HELPER___DOES_TIME_END_AFTER_DATE__ABSTRACTTIME_DATE);
		createEOperation(privacyPolicyHelperEClass,
				PRIVACY_POLICY_HELPER___DOES_TIME_START_BEFORE_DATE__ABSTRACTTIME_DATE);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___HAS_DEFINED_END__ABSTRACTTIME);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___END_OF_TIME__ABSTRACTTIME);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___IS_DATE_IN_INTERVAL__ABSTRACTTIME_DATE);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___LEGAL_AGE_LIMIT_FOR__PRINCIPAL);
		createEOperation(privacyPolicyHelperEClass, PRIVACY_POLICY_HELPER___IS_IN_EEA__LOCATION);

		whereEClass = createEClass(WHERE);
		createEReference(whereEClass, WHERE__SOURCE);
		createEReference(whereEClass, WHERE__DESTINATION);
		createEOperation(whereEClass, WHERE___EQUALS__WHERE);

		documentEClass = createEClass(DOCUMENT);
		createEAttribute(documentEClass, DOCUMENT__DOCUMENT_TYPE);

		abstractPaperEClass = createEClass(ABSTRACT_PAPER);
		createEReference(abstractPaperEClass, ABSTRACT_PAPER__PROVIDED_BY);
		createEAttribute(abstractPaperEClass, ABSTRACT_PAPER__TERMINATION_EXPLANATION);
		createEAttribute(abstractPaperEClass, ABSTRACT_PAPER__START_DATE);
		createEAttribute(abstractPaperEClass, ABSTRACT_PAPER__TERMINATION_DATE);
		createEAttribute(abstractPaperEClass, ABSTRACT_PAPER__LOCATION);
		createEAttribute(abstractPaperEClass, ABSTRACT_PAPER__DESCRIPTION);

		abstractComplaintActionEClass = createEClass(ABSTRACT_COMPLAINT_ACTION);

		withdrawEClass = createEClass(WITHDRAW);
		createEReference(withdrawEClass, WITHDRAW__SUBJECT);

		complaintBasedOnDataEClass = createEClass(COMPLAINT_BASED_ON_DATA);
		createEReference(complaintBasedOnDataEClass, COMPLAINT_BASED_ON_DATA__SUBJECT);
		createEAttribute(complaintBasedOnDataEClass, COMPLAINT_BASED_ON_DATA__TYPE);

		sharedPrivacyDataEClass = createEClass(SHARED_PRIVACY_DATA);
		createEAttribute(sharedPrivacyDataEClass, SHARED_PRIVACY_DATA__ADDITIONAL_PROTECTION_CONTROLS);
		createEReference(sharedPrivacyDataEClass, SHARED_PRIVACY_DATA__PRIVACYDATA);
		createEAttribute(sharedPrivacyDataEClass, SHARED_PRIVACY_DATA__ORIGIN);
		createEAttribute(sharedPrivacyDataEClass, SHARED_PRIVACY_DATA__DATA_SOURCE);

		denialEClass = createEClass(DENIAL);
		createEAttribute(denialEClass, DENIAL__WHEN);
		createEReference(denialEClass, DENIAL__APPROVED_BY);
		createEAttribute(denialEClass, DENIAL__REASON);
		createEReference(denialEClass, DENIAL__BASED_ON_STATEMENTS);

		notificationEClass = createEClass(NOTIFICATION);
		createEAttribute(notificationEClass, NOTIFICATION__TYPE);
		createEReference(notificationEClass, NOTIFICATION__NOTIFIERS);
		createEReference(notificationEClass, NOTIFICATION__RECEIVERS);
		createEReference(notificationEClass, NOTIFICATION__CAUSED_BY);
		createEAttribute(notificationEClass, NOTIFICATION__WHEN);

		notificationInfoEClass = createEClass(NOTIFICATION_INFO);

		abstractComplaintEClass = createEClass(ABSTRACT_COMPLAINT);
		createEAttribute(abstractComplaintEClass, ABSTRACT_COMPLAINT__STATUS);
		createEReference(abstractComplaintEClass, ABSTRACT_COMPLAINT__DENIAL_REASON);

		complaintBasedOnActionEClass = createEClass(COMPLAINT_BASED_ON_ACTION);
		createEReference(complaintBasedOnActionEClass, COMPLAINT_BASED_ON_ACTION__STATEMENT);
		createEAttribute(complaintBasedOnActionEClass, COMPLAINT_BASED_ON_ACTION__TYPE);

		// Create enums
		dataOriginEEnum = createEEnum(DATA_ORIGIN);
		dataTypeEEnum = createEEnum(DATA_TYPE);
		documentTypeEEnum = createEEnum(DOCUMENT_TYPE);
		timePrepositionEEnum = createEEnum(TIME_PREPOSITION);
		principalTypeEEnum = createEEnum(PRINCIPAL_TYPE);
		principalScopeEEnum = createEEnum(PRINCIPAL_SCOPE);
		actionEEnum = createEEnum(ACTION);
		locationTypeEEnum = createEEnum(LOCATION_TYPE);
		processingReasonEEnum = createEEnum(PROCESSING_REASON);
		processingReasonSubtypeEEnum = createEEnum(PROCESSING_REASON_SUBTYPE);
		consentFormatEEnum = createEEnum(CONSENT_FORMAT);
		consentTypeEEnum = createEEnum(CONSENT_TYPE);
		complaintBasedOnActionTypeEEnum = createEEnum(COMPLAINT_BASED_ON_ACTION_TYPE);
		complaintBasedOnDataTypeEEnum = createEEnum(COMPLAINT_BASED_ON_DATA_TYPE);
		notificationTypeEEnum = createEEnum(NOTIFICATION_TYPE);
		complaintStatusEEnum = createEEnum(COMPLAINT_STATUS);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		privacyPolicyEClass.getESuperTypes().add(this.getNamedElement());
		policyStatementEClass.getESuperTypes().add(this.getNotificationInfo());
		privacyDataEClass.getESuperTypes().add(this.getNamedElement());
		serviceEClass.getESuperTypes().add(this.getNamedElement());
		providerEClass.getESuperTypes().add(this.getNamedElement());
		principalEClass.getESuperTypes().add(this.getNamedElement());
		locationEClass.getESuperTypes().add(this.getNamedElement());
		timeIntervalEClass.getESuperTypes().add(this.getAbstractTime());
		timeStatementEClass.getESuperTypes().add(this.getAbstractTime());
		consentEClass.getESuperTypes().add(this.getAbstractPaper());
		contractEClass.getESuperTypes().add(this.getAbstractPaper());
		complaintEClass.getESuperTypes().add(this.getNotificationInfo());
		documentEClass.getESuperTypes().add(this.getAbstractPaper());
		abstractPaperEClass.getESuperTypes().add(this.getNamedElement());
		withdrawEClass.getESuperTypes().add(this.getAbstractComplaintAction());
		complaintBasedOnDataEClass.getESuperTypes().add(this.getAbstractComplaint());
		sharedPrivacyDataEClass.getESuperTypes().add(this.getNamedElement());
		denialEClass.getESuperTypes().add(this.getNamedElement());
		notificationEClass.getESuperTypes().add(this.getNamedElement());
		notificationInfoEClass.getESuperTypes().add(this.getNamedElement());
		abstractComplaintEClass.getESuperTypes().add(this.getAbstractComplaintAction());
		complaintBasedOnActionEClass.getESuperTypes().add(this.getAbstractComplaint());

		// Initialize classes, features, and operations; add parameters
		initEClass(namedElementEClass, NamedElement.class, "NamedElement", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNamedElement_Name(), ecorePackage.getEString(), "name", null, 1, 1, NamedElement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(privacyPolicyEClass, PrivacyPolicy.class, "PrivacyPolicy", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPrivacyPolicy_PolicyStatements(), this.getPolicyStatement(), null, "policyStatements", null,
				0, -1, PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_Owner(), this.getPrincipal(), null, "owner", null, 1, 1, PrivacyPolicy.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllPrincipals(), this.getPrincipal(), null, "allPrincipals", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_Locations(), this.getLocation(), null, "locations", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPrivacyPolicy_DefaultProtectionControls(), ecorePackage.getEString(),
				"defaultProtectionControls", null, 0, -1, PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllServices(), this.getService(), null, "allServices", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllProviders(), this.getProvider(), null, "allProviders", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_ConfigurationManager(), this.getConfigurationManager(), null,
				"configurationManager", null, 1, 1, PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllDatas(), this.getPrivacyData(), null, "allDatas", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllComplaints(), this.getComplaint(), null, "allComplaints", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_PrivacyPolicyHelper(), this.getPrivacyPolicyHelper(), null,
				"privacyPolicyHelper", null, 1, 1, PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllDenials(), this.getDenial(), null, "allDenials", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllConsents(), this.getConsent(), null, "allConsents", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllContracts(), this.getContract(), null, "allContracts", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllDocuments(), this.getDocument(), null, "allDocuments", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_Notifications(), this.getNotification(), null, "notifications", null, 0, -1,
				PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrivacyPolicy_AllSharedPrivacyData(), this.getSharedPrivacyData(), null,
				"allSharedPrivacyData", null, 0, -1, PrivacyPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(policyStatementEClass, PolicyStatement.class, "PolicyStatement", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPolicyStatement_When(), this.getAbstractTime(), null, "when", null, 0, 1,
				PolicyStatement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_Who(), this.getPrincipal(), null, "who", null, 1, 1, PolicyStatement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_Why(), this.getPurpose(), null, "why", null, 1, 1, PolicyStatement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_What(), this.getWhat(), null, "what", null, 1, 1, PolicyStatement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_How(), this.getHow(), null, "how", null, 0, 1, PolicyStatement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_Whose(), this.getPrincipal(), null, "whose", null, 0, 1,
				PolicyStatement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_Whom(), this.getPrincipal(), null, "whom", null, 0, 1, PolicyStatement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_Where(), this.getWhere(), null, "where", null, 0, 1, PolicyStatement.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolicyStatement_CausedBy(), this.getComplaint(), null, "causedBy", null, 0, 1,
				PolicyStatement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getPolicyStatement__DateShouldBeDefinedForType__Action(),
				ecorePackage.getEBoolean(), "dateShouldBeDefinedForType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAction(), "actionType", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__CausedByShouldBeDefinedForType__Action(), ecorePackage.getEBoolean(),
				"causedByShouldBeDefinedForType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAction(), "actionType", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__DocumentIsNeededForPurpose__DocumentType_ProcessingReason(),
				ecorePackage.getEBoolean(), "documentIsNeededForPurpose", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getDocumentType(), "documentType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getProcessingReason(), "processingReason", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__HasProcessingReason__ProcessingReason(), ecorePackage.getEBoolean(),
				"hasProcessingReason", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getProcessingReason(), "processingReason", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getPolicyStatement__IsContractProvidedBySubject(), ecorePackage.getEBoolean(),
				"isContractProvidedBySubject", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__ProcessingOfDataEndsBy__SharedPrivacyData_Date(),
				ecorePackage.getEBoolean(), "processingOfDataEndsBy", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getSharedPrivacyData(), "data", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__ProcessingEndsBy__Date(), ecorePackage.getEBoolean(),
				"processingEndsBy", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__HasExplicitConsentFor__SharedPrivacyData(), ecorePackage.getEBoolean(),
				"hasExplicitConsentFor", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getSharedPrivacyData(), "data", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__InformsDataSubject__Notification(), ecorePackage.getEBoolean(),
				"informsDataSubject", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getNotification(), "notification", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolicyStatement__IsBasedOnConsentOrContract__SharedPrivacyData(),
				ecorePackage.getEBoolean(), "isBasedOnConsentOrContract", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getSharedPrivacyData(), "data", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getPolicyStatement__IsTransferToThirdCountry(), ecorePackage.getEBoolean(),
				"isTransferToThirdCountry", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getPolicyStatement__IsResearchWithSafeguards(), ecorePackage.getEBoolean(),
				"isResearchWithSafeguards", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getPolicyStatement__UsesProviderOutsideEEA(), ecorePackage.getEBoolean(),
				"usesProviderOutsideEEA", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(privacyDataEClass, PrivacyData.class, "PrivacyData", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPrivacyData_Type(), this.getDataType(), "type", "General", 1, 1, PrivacyData.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(serviceEClass, Service.class, "Service", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getService_Subservices(), this.getService(), null, "subservices", null, 0, -1, Service.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(providerEClass, Provider.class, "Provider", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getProvider_Provide(), this.getService(), null, "provide", null, 0, -1, Provider.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getProvider_Located(), this.getLocation(), null, "located", null, 1, 1, Provider.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(principalEClass, Principal.class, "Principal", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPrincipal_SubPrincipals(), this.getPrincipal(), null, "subPrincipals", null, 0, -1,
				Principal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPrincipal_Type(), this.getPrincipalType(), "type", null, 1, 1, Principal.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPrincipal_Scope(), this.getPrincipalScope(), "scope", null, 1, 1, Principal.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrincipal_ResponsiblePersons(), this.getPrincipal(), null, "responsiblePersons", null, 0, -1,
				Principal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPrincipal_Inhabits(), this.getLocation(), null, "inhabits", null, 0, 1, Principal.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPrincipal_Birthdate(), ecorePackage.getEDate(), "birthdate", null, 0, 1, Principal.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPrincipal_Age(), ecorePackage.getEInt(), "age", null, 1, 1, Principal.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, IS_DERIVED, IS_ORDERED);

		op = initEOperation(getPrincipal__Equals__Principal(), ecorePackage.getEBoolean(), "equals", 1, 1, IS_UNIQUE,
				IS_ORDERED);
		addEParameter(op, this.getPrincipal(), "observed", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(locationEClass, Location.class, "Location", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLocation_IsEUMember(), ecorePackage.getEBoolean(), "isEUMember", null, 1, 1, Location.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLocation_Type(), this.getLocationType(), "type", null, 1, 1, Location.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLocation_SubLocations(), this.getLocation(), null, "subLocations", null, 0, -1,
				Location.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLocation_LegalAgeLimit(), ecorePackage.getEInt(), "legalAgeLimit", "16", 1, 1, Location.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getLocation__Equals__Location(), ecorePackage.getEBoolean(), "equals", 1, 1, IS_UNIQUE,
				IS_ORDERED);
		addEParameter(op, this.getLocation(), "observed", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(abstractTimeEClass, AbstractTime.class, "AbstractTime", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(timeIntervalEClass, TimeInterval.class, "TimeInterval", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTimeInterval_Start(), this.getTimeStatement(), null, "start", null, 1, 1, TimeInterval.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimeInterval_End(), this.getTimeStatement(), null, "end", null, 1, 1, TimeInterval.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getTimeInterval__IsTypeDefinedWithOtherType__TimePreposition_TimePreposition(),
				ecorePackage.getEBoolean(), "isTypeDefinedWithOtherType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getTimePreposition(), "firstPrepositionType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getTimePreposition(), "secondPrepositionType", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getTimeInterval__IsTypeForbidden__TimePreposition(), ecorePackage.getEBoolean(),
				"isTypeForbidden", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getTimePreposition(), "prepositionType", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getTimeInterval__IsValid__TimePreposition_TimePreposition(), ecorePackage.getEBoolean(),
				"isValid", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getTimePreposition(), "firstPrepositionType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getTimePreposition(), "secondPrepositionType", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(timeStatementEClass, TimeStatement.class, "TimeStatement", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimeStatement_Preposition(), this.getTimePreposition(), "preposition", null, 1, 1,
				TimeStatement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimeStatement_DateTime(), ecorePackage.getEDate(), "dateTime", null, 1, 1,
				TimeStatement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(purposeEClass, Purpose.class, "Purpose", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPurpose_ProcessingReason(), this.getProcessingReason(), "processingReason", null, 1, 1,
				Purpose.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getPurpose_ProcessingReasonSubtype(), this.getProcessingReasonSubtype(),
				"processingReasonSubtype", null, 1, 1, Purpose.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				!IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPurpose_SubPurposes(), this.getPurpose(), null, "subPurposes", null, 0, -1, Purpose.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPurpose_Details(), ecorePackage.getEString(), "details", null, 0, 1, Purpose.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getPurpose__IsValid__Purpose(), ecorePackage.getEBoolean(), "isValid", 1, 1, IS_UNIQUE,
				IS_ORDERED);
		addEParameter(op, this.getPurpose(), "purpose", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPurpose__IsSubPurposeValid__ProcessingReason_EList(), ecorePackage.getEBoolean(),
				"isSubPurposeValid", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getProcessingReason(), "reason", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getProcessingReasonSubtype(), "subreasons", 0, -1, !IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPurpose__ContainsAllowedPurposeReasonAndSubreason__ProcessingReason_EList(),
				ecorePackage.getEBoolean(), "containsAllowedPurposeReasonAndSubreason", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getProcessingReason(), "allowedReason", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getProcessingReasonSubtype(), "allowedSubreasons", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getPurpose__AllPurposes(), this.getPurpose(), "allPurposes", 0, -1, IS_UNIQUE, !IS_ORDERED);

		initEClass(whatEClass, What.class, "What", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getWhat_Actions(), this.getAction(), "actions", null, 1, -1, What.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getWhat_Providers(), this.getProvider(), null, "providers", null, 0, -1, What.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getWhat_Datas(), this.getSharedPrivacyData(), null, "datas", null, 0, -1, What.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(howEClass, How.class, "How", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getHow_Documents(), this.getDocument(), null, "documents", null, 0, -1, How.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEReference(getHow_Consent(), this.getConsent(), null, "consent", null, 0, 1, How.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEReference(getHow_Contract(), this.getContract(), null, "contract", null, 0, 1, How.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);

		initEClass(consentEClass, Consent.class, "Consent", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getConsent_Format(), this.getConsentFormat(), "format", null, 0, 1, Consent.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConsent_Type(), this.getConsentType(), "type", null, 0, 1, Consent.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(contractEClass, Contract.class, "Contract", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getContract_Provider(), this.getProvider(), null, "provider", null, 0, 1, Contract.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getContract_Documents(), this.getDocument(), null, "documents", null, 0, -1, Contract.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(configurationManagerEClass, ConfigurationManager.class, "ConfigurationManager", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getConfigurationManager_DataSources(), ecorePackage.getEString(), "dataSources", null, 0, -1,
				ConfigurationManager.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConfigurationManager_ProtectionControlMethods(), ecorePackage.getEString(),
				"protectionControlMethods", null, 0, -1, ConfigurationManager.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(complaintEClass, Complaint.class, "Complaint", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getComplaint_Who(), this.getPrincipal(), null, "who", null, 1, 1, Complaint.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEAttribute(getComplaint_When(), ecorePackage.getEDate(), "when", null, 1, 1, Complaint.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComplaint_Reason(), ecorePackage.getEString(), "reason", null, 0, 1, Complaint.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComplaint_ResponseDeadline(), ecorePackage.getEDate(), "responseDeadline", null, 0, 1,
				Complaint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getComplaint_Action(), this.getAbstractComplaintAction(), null, "action", null, 1, 1,
				Complaint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getComplaint__DoesPolicyStatementExists__Action_ComplaintBasedOnDataType(),
				ecorePackage.getEBoolean(), "doesPolicyStatementExists", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAction(), "actionType", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getComplaintBasedOnDataType(), "type", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(privacyPolicyHelperEClass, PrivacyPolicyHelper.class, "PrivacyPolicyHelper", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		op = initEOperation(getPrivacyPolicyHelper__IsPolicyControlValid__String(), ecorePackage.getEBoolean(),
				"isPolicyControlValid", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEString(), "policyControl", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__IsDataSourceValid__String(), ecorePackage.getEBoolean(),
				"isDataSourceValid", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEString(), "dataSource", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__AreIntervalsOverlap__AbstractTime_AbstractTime(),
				ecorePackage.getEBoolean(), "areIntervalsOverlap", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time1", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time2", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__AreDatesOverlap__AbstractTime_Date(), ecorePackage.getEBoolean(),
				"areDatesOverlap", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__DoesIntervalStartBeforeInterval__AbstractTime_AbstractTime(),
				ecorePackage.getEBoolean(), "doesIntervalStartBeforeInterval", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "startInterval", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "finishInterval", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__IsDateBeforeInterval__AbstractTime_Date(),
				ecorePackage.getEBoolean(), "isDateBeforeInterval", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__IsDateAfterInterval__AbstractTime_Date(),
				ecorePackage.getEBoolean(), "isDateAfterInterval", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__DoesTimeEndAfterDate__AbstractTime_Date(),
				ecorePackage.getEBoolean(), "doesTimeEndAfterDate", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__DoesTimeStartBeforeDate__AbstractTime_Date(),
				ecorePackage.getEBoolean(), "doesTimeStartBeforeDate", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__HasDefinedEnd__AbstractTime(), ecorePackage.getEBoolean(),
				"hasDefinedEnd", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__EndOfTime__AbstractTime(), ecorePackage.getEDate(), "endOfTime", 1,
				1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__IsDateInInterval__AbstractTime_Date(), ecorePackage.getEBoolean(),
				"isDateInInterval", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getAbstractTime(), "time", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDate(), "date", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__LegalAgeLimitFor__Principal(), ecorePackage.getEInt(),
				"legalAgeLimitFor", 1, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getPrincipal(), "principal", 1, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPrivacyPolicyHelper__IsInEEA__Location(), ecorePackage.getEBoolean(), "isInEEA", 1, 1,
				IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getLocation(), "location", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(whereEClass, Where.class, "Where", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getWhere_Source(), this.getLocation(), null, "source", null, 0, 1, Where.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEReference(getWhere_Destination(), this.getLocation(), null, "destination", null, 0, 1, Where.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getWhere__Equals__Where(), ecorePackage.getEBoolean(), "equals", 1, 1, IS_UNIQUE,
				IS_ORDERED);
		addEParameter(op, this.getWhere(), "observed", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(documentEClass, Document.class, "Document", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDocument_DocumentType(), this.getDocumentType(), "documentType", null, 0, 1, Document.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractPaperEClass, AbstractPaper.class, "AbstractPaper", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractPaper_ProvidedBy(), this.getPrincipal(), null, "providedBy", null, 0, 1,
				AbstractPaper.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAbstractPaper_TerminationExplanation(), ecorePackage.getEString(), "terminationExplanation",
				null, 0, 1, AbstractPaper.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAbstractPaper_StartDate(), ecorePackage.getEDate(), "startDate", null, 1, 1,
				AbstractPaper.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getAbstractPaper_TerminationDate(), ecorePackage.getEDate(), "terminationDate", null, 0, 1,
				AbstractPaper.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getAbstractPaper_Location(), ecorePackage.getEString(), "location", null, 1, 1,
				AbstractPaper.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getAbstractPaper_Description(), ecorePackage.getEString(), "description", null, 0, 1,
				AbstractPaper.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(abstractComplaintActionEClass, AbstractComplaintAction.class, "AbstractComplaintAction", IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(withdrawEClass, Withdraw.class, "Withdraw", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getWithdraw_Subject(), this.getConsent(), null, "subject", null, 1, 1, Withdraw.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(complaintBasedOnDataEClass, ComplaintBasedOnData.class, "ComplaintBasedOnData", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getComplaintBasedOnData_Subject(), this.getPrivacyData(), null, "subject", null, 1, -1,
				ComplaintBasedOnData.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE,
				IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComplaintBasedOnData_Type(), this.getComplaintBasedOnDataType(), "type", null, 1, 1,
				ComplaintBasedOnData.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sharedPrivacyDataEClass, SharedPrivacyData.class, "SharedPrivacyData", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSharedPrivacyData_AdditionalProtectionControls(), ecorePackage.getEString(),
				"additionalProtectionControls", null, 0, -1, SharedPrivacyData.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSharedPrivacyData_Privacydata(), this.getPrivacyData(), null, "privacydata", null, 1, 1,
				SharedPrivacyData.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSharedPrivacyData_Origin(), this.getDataOrigin(), "origin", "DataSubject", 1, 1,
				SharedPrivacyData.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getSharedPrivacyData_DataSource(), ecorePackage.getEString(), "dataSource", null, 0, 1,
				SharedPrivacyData.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(denialEClass, Denial.class, "Denial", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDenial_When(), ecorePackage.getEDate(), "when", null, 1, 1, Denial.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDenial_ApprovedBy(), this.getPrincipal(), null, "approvedBy", null, 1, 1, Denial.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDenial_Reason(), ecorePackage.getEString(), "reason", null, 0, 1, Denial.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDenial_BasedOnStatements(), this.getPolicyStatement(), null, "basedOnStatements", null, 0, -1,
				Denial.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(notificationEClass, Notification.class, "Notification", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNotification_Type(), this.getNotificationType(), "type", null, 1, 1, Notification.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNotification_Notifiers(), this.getPrincipal(), null, "notifiers", null, 1, -1,
				Notification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNotification_Receivers(), this.getPrincipal(), null, "receivers", null, 1, -1,
				Notification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNotification_CausedBy(), this.getNotificationInfo(), null, "causedBy", null, 1, 1,
				Notification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNotification_When(), ecorePackage.getEDate(), "when", null, 1, 1, Notification.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(notificationInfoEClass, NotificationInfo.class, "NotificationInfo", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(abstractComplaintEClass, AbstractComplaint.class, "AbstractComplaint", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAbstractComplaint_Status(), this.getComplaintStatus(), "status", null, 1, 1,
				AbstractComplaint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getAbstractComplaint_DenialReason(), this.getDenial(), null, "denialReason", null, 0, 1,
				AbstractComplaint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(complaintBasedOnActionEClass, ComplaintBasedOnAction.class, "ComplaintBasedOnAction", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getComplaintBasedOnAction_Statement(), this.getPolicyStatement(), null, "statement", null, 1, 1,
				ComplaintBasedOnAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE,
				IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComplaintBasedOnAction_Type(), this.getComplaintBasedOnActionType(), "type", "Objection", 1,
				1, ComplaintBasedOnAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(dataOriginEEnum, DataOrigin.class, "DataOrigin");
		addEEnumLiteral(dataOriginEEnum, DataOrigin.DATA_SUBJECT);
		addEEnumLiteral(dataOriginEEnum, DataOrigin.THIRD_PARTY);
		addEEnumLiteral(dataOriginEEnum, DataOrigin.MADE_PUBLIC_BY_DATA_SUBJECT);

		initEEnum(dataTypeEEnum, DataType.class, "DataType");
		addEEnumLiteral(dataTypeEEnum, DataType.BIOMETRIC);
		addEEnumLiteral(dataTypeEEnum, DataType.GENERAL);
		addEEnumLiteral(dataTypeEEnum, DataType.GENETIC);
		addEEnumLiteral(dataTypeEEnum, DataType.POLITICAL_OPINION);
		addEEnumLiteral(dataTypeEEnum, DataType.RACIAL_OR_ETHNIC_ORIGIN);
		addEEnumLiteral(dataTypeEEnum, DataType.BELIEFS);
		addEEnumLiteral(dataTypeEEnum, DataType.SEX_LIFE);
		addEEnumLiteral(dataTypeEEnum, DataType.RELIGIOUS);
		addEEnumLiteral(dataTypeEEnum, DataType.HEALTH);
		addEEnumLiteral(dataTypeEEnum, DataType.JUDICIAL);
		addEEnumLiteral(dataTypeEEnum, DataType.TRADE_UNION_MEMBERSHIP);

		initEEnum(documentTypeEEnum, DocumentType.class, "DocumentType");
		addEEnumLiteral(documentTypeEEnum, DocumentType.CHILD_CUSTODY);
		addEEnumLiteral(documentTypeEEnum, DocumentType.COURT_APPROVAL);
		addEEnumLiteral(documentTypeEEnum, DocumentType.CONTROLLER_APPROVAL);
		addEEnumLiteral(documentTypeEEnum, DocumentType.TRANSFER_CERTIFICATE);
		addEEnumLiteral(documentTypeEEnum, DocumentType.LEGAL_PROVISION);

		initEEnum(timePrepositionEEnum, TimePreposition.class, "TimePreposition");
		addEEnumLiteral(timePrepositionEEnum, TimePreposition.FROM);
		addEEnumLiteral(timePrepositionEEnum, TimePreposition.TO);
		addEEnumLiteral(timePrepositionEEnum, TimePreposition.AT);
		addEEnumLiteral(timePrepositionEEnum, TimePreposition.UNTIL);
		addEEnumLiteral(timePrepositionEEnum, TimePreposition.BEFORE);
		addEEnumLiteral(timePrepositionEEnum, TimePreposition.AFTER);

		initEEnum(principalTypeEEnum, PrincipalType.class, "PrincipalType");
		addEEnumLiteral(principalTypeEEnum, PrincipalType.LEGAL_ENTITY);
		addEEnumLiteral(principalTypeEEnum, PrincipalType.NATURAL_PERSON);

		initEEnum(principalScopeEEnum, PrincipalScope.class, "PrincipalScope");
		addEEnumLiteral(principalScopeEEnum, PrincipalScope.IN);
		addEEnumLiteral(principalScopeEEnum, PrincipalScope.OUT);
		addEEnumLiteral(principalScopeEEnum, PrincipalScope.UNKNOWN);

		initEEnum(actionEEnum, Action.class, "Action");
		addEEnumLiteral(actionEEnum, Action.STORE);
		addEEnumLiteral(actionEEnum, Action.ACCESS);
		addEEnumLiteral(actionEEnum, Action.COLLECTING);
		addEEnumLiteral(actionEEnum, Action.PROFILING);
		addEEnumLiteral(actionEEnum, Action.ERASURE);
		addEEnumLiteral(actionEEnum, Action.RECTIFICATION);
		addEEnumLiteral(actionEEnum, Action.TRANSFER);
		addEEnumLiteral(actionEEnum, Action.STOP_PROCESSING);
		addEEnumLiteral(actionEEnum, Action.DATA_PORTABILITY);
		addEEnumLiteral(actionEEnum, Action.RESTRICT_PROCESSING);
		addEEnumLiteral(actionEEnum, Action.LIFT_RESTRICTION);

		initEEnum(locationTypeEEnum, LocationType.class, "LocationType");
		addEEnumLiteral(locationTypeEEnum, LocationType.UNION);
		addEEnumLiteral(locationTypeEEnum, LocationType.COUNTRY);
		addEEnumLiteral(locationTypeEEnum, LocationType.REGION);

		initEEnum(processingReasonEEnum, ProcessingReason.class, "ProcessingReason");
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.RESEARCH);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.PUBLIC_HEALTH);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.OUT_OF_SCOPE);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.PUBLIC_INTEREST);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.STATISTICAL_PURPOSES);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.EXERCISING_SPECIFIC_RIGHTS);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.MARKETING);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.TESTING);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.PROFILING);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.PROTECT_THE_VITAL_INTERESTS_OF_THE_DATA_SUBJECT);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.LEGITIMATE_INTERESTS);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.STOP_PROCESSING);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.CONTRACT_PERFORMANCE);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.LEGAL_OBLIGATION);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.NOT_FOR_PROFIT_BODY_ACTIVITY);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.HEALTH_CARE);
		addEEnumLiteral(processingReasonEEnum, ProcessingReason.LEGAL_CLAIMS);

		initEEnum(processingReasonSubtypeEEnum, ProcessingReasonSubtype.class, "ProcessingReasonSubtype");
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.NONE);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PREVENTION);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.INVESTIGATION);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.DETECTION);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PROSECUTION);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PREVENTION_OF_THREATS);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.OUT_OF_EU);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PERSONAL_ACTIVITY);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.SPECIAL_SCOPE_OF_ACTIVITY);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.EMPLOYMENT);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.SOCIAL_SECURITY);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.SOCIAL_PROTECTION);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PHYSICALLY_INCAPABLE);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.LEGALLY_INCAPABLE);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.STATISTICAL);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.HISTORICAL);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.SCIENTIFIC);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.OTHER);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PRE_CONTRACTUAL);
		addEEnumLiteral(processingReasonSubtypeEEnum, ProcessingReasonSubtype.PROTECTION_OF_RIGHTS_OF_OTHERS);

		initEEnum(consentFormatEEnum, ConsentFormat.class, "ConsentFormat");
		addEEnumLiteral(consentFormatEEnum, ConsentFormat.WRITTEN);
		addEEnumLiteral(consentFormatEEnum, ConsentFormat.VERBAL);
		addEEnumLiteral(consentFormatEEnum, ConsentFormat.NON_VERBAL);

		initEEnum(consentTypeEEnum, ConsentType.class, "ConsentType");
		addEEnumLiteral(consentTypeEEnum, ConsentType.EXPLICIT);
		addEEnumLiteral(consentTypeEEnum, ConsentType.IMPLIED);
		addEEnumLiteral(consentTypeEEnum, ConsentType.INFORMED);
		addEEnumLiteral(consentTypeEEnum, ConsentType.UNANIMOUS);
		addEEnumLiteral(consentTypeEEnum, ConsentType.SUBSTITUTED);

		initEEnum(complaintBasedOnActionTypeEEnum, ComplaintBasedOnActionType.class, "ComplaintBasedOnActionType");
		addEEnumLiteral(complaintBasedOnActionTypeEEnum, ComplaintBasedOnActionType.OBJECTION);
		addEEnumLiteral(complaintBasedOnActionTypeEEnum, ComplaintBasedOnActionType.RESTRICTION);

		initEEnum(complaintBasedOnDataTypeEEnum, ComplaintBasedOnDataType.class, "ComplaintBasedOnDataType");
		addEEnumLiteral(complaintBasedOnDataTypeEEnum, ComplaintBasedOnDataType.ERASURE);
		addEEnumLiteral(complaintBasedOnDataTypeEEnum, ComplaintBasedOnDataType.RECTIFICATION);

		initEEnum(notificationTypeEEnum, NotificationType.class, "NotificationType");
		addEEnumLiteral(notificationTypeEEnum, NotificationType.ERASURE);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.WITHDRAW);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.RECTIFICATION);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.DATA_COLLECTING);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.STOP_PROCESSING);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.THIRD_PARTY_TRANSFER);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.EXECUTED_RECTIFICATION);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.EXECUTED_ERASURE);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.RESTRICTION);
		addEEnumLiteral(notificationTypeEEnum, NotificationType.RESTRICTION_LIFTED);

		initEEnum(complaintStatusEEnum, ComplaintStatus.class, "ComplaintStatus");
		addEEnumLiteral(complaintStatusEEnum, ComplaintStatus.PENDING);
		addEEnumLiteral(complaintStatusEEnum, ComplaintStatus.ACCEPTED);
		addEEnumLiteral(complaintStatusEEnum, ComplaintStatus.DENIED);
		addEEnumLiteral(complaintStatusEEnum, ComplaintStatus.EXECUTED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/OCL/Import
		createImportAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
		// http:///org/eclipse/emf/ecore/util/ExtendedMetaData
		createExtendedMetaDataAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/OCL/Import</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createImportAnnotations() {
		String source = "http://www.eclipse.org/OCL/Import";
		addAnnotation(this, source, new String[] { "ecore", "http://www.eclipse.org/emf/2002/Ecore" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source,
				new String[] { "invocationDelegates", "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot",
						"settingDelegates", "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "validationDelegates",
						"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot" });
		addAnnotation(privacyPolicyEClass, source, new String[] { "constraints",
				"UniquePolicyStatementName UniquePrincipalNamePerType UniquePrivacyDataName UniqueSharedPrivacyDataName UniqueServiceName UniqueProviderName UniqueDocumentName UniqueConsentName UniqueContractName UniqueComplaintName UniqueLocationPerType ProtectionControlShouldExistInConfiguration OwnerShouldHaveDefinedInhabits" });
		addAnnotation(policyStatementEClass, source, new String[] { "constraints",
				"DateShouldBeDefinedForAccessAction DateShouldBeDefinedForStoreAction WhereShouldBeDefinedForTransferAction CourtApprovalOrLegalProvisionIsNeededForPublicInterestPurpose ControllerApprovalIsNeededForLegitimateInterestsPurpose ControllerApprovalIsNeededForProtectTheVitalInterestsOfTheDataSubjectPurpose StopProcessingPurposeForActionStopProcessing ExpiredDocument MissingConsentForCollecting UndefinedPurposeForActionOrUserDoesNotHavePermission ExpiredConsent ExpiredConsentForCollecting WithdrawnConsent JuvenileDataShouldBeUsedWithDocumentOfTypeChildCustodyProvidedByResponsiblePerson ProcessingOfSpecialCategories SubjectShouldBeNotifiedAboutCollecting SubjectShouldBeNotifiedAboutTransferToThirdCountry CausedByShouldBeDefinedForRectificationAction SubjectShouldBeNotifiedAboutExecutedErasure SubjectShouldBeNotifiedAboutExecutedRectification WhomShouldBeDefinedForTransfer MissingConsentOrContractForDataPortability SubjectShouldBeNotifiedAboutStopProcessing CausedByShouldBeDefinedForStopProcessingAction MissingConsentOrTransferCertificate MissingContractForContractPerformance ExpiredContract LegalProvisionIsNeededForLegalObligationPurpose ProcessingAfterErasureDate ProcessingOfCriminalConvictionData NotForProfitBodyDataShouldNotBeTransferred CausedByAndDateShouldBeDefinedForRestriction ProcessingDuringRestriction SubjectShouldBeNotifiedBeforeLiftingRestriction RestrictionShouldNotBeLiftedBeforeObjectionDecision DateShouldBeDefinedForCollectingAction RecipientsShouldBeNotifiedAboutExecutedErasure RecipientsShouldBeNotifiedAboutExecutedRectification MissingContractWithProcessor" });
		addAnnotation(principalEClass, source, new String[] { "constraints",
				"NaturalPersonCannotContainSubPrincipals JuvenileShouldHaveResponsiblePerson" });
		addAnnotation(timeIntervalEClass, source, new String[] { "constraints",
				"OnlyAfterOrAfterWithBefore OnlyFromOrFromWithTo AtTypeShouldBeDefinedAlone UntilTypeShouldBeDefinedAlone AfterStatementBeforeBeforeStatement FromStatementBeforeToStatement" });
		addAnnotation(purposeEClass, source, new String[] { "constraints",
				"ResearchShouldNotContainThisSubReason PublicHealthShouldNotContainSubReason OutOfScopeShouldNotContainThisSubReason PublicInterestShouldNotContainThisSubReason StatisticalPurposesShouldNotContainSubReason ExercisingSpecificRightsPurposesCannotContainThisSubReason MarketingShouldNotContainSubReason TestingShouldNotContainSubReason ProfilingShouldNotContainSubReason ProtectTheVitalInterestsOfTheDataSubjectShouldNotContainThisSubReason LegitimateInterestsShouldNotContainThisSubReason StopProcessingShouldNotContainSubReason ContractPerformanceCannotContainThisSubReason LegalObligationShouldNotContainSubReason LegalClaimsShouldNotContainThisSubReason HealthCareShouldNotContainSubReason NotForProfitBodyActivityShouldNotContainSubReason" });
		addAnnotation(complaintEClass, source, new String[] { "constraints",
				"UserDoesNotHavePermissionToWithdrawConsent ConsentWithdrawalShouldBeExecutedAsSoonAsPossible SubjectShouldBeNotifiedAboutExistingComplaintForRectification SubjectShouldBeNotifiedAboutExistingComplaintForErasure CannotIdentifyDataFromComplaint RectificationShouldBeExecutedAsSoonAsPossible ErasureShouldBeExecutedAsSoonAsPossible InvalidTypeOfPurposeForAnObject UserDoesNotHavePermissionToComplain StopProcessingShouldBeExecutedAsSoonAsPossible RestrictionShouldBeExecutedAsSoonAsPossible RecipientsShouldBeNotifiedAboutRestriction RequestShouldBeHandledWithinDeadline DataShouldBeErasedAfterConsentWithdrawal" });
		addAnnotation(abstractPaperEClass, source,
				new String[] { "constraints", "StartDateShouldBeBeforeTerminationDate PaperShouldHaveParty" });
		addAnnotation(sharedPrivacyDataEClass, source, new String[] { "constraints",
				"AdditionalProtectionControlShouldExistInConfiguration DataSourceShouldExistInConfiguration" });
		addAnnotation(notificationEClass, source, new String[] { "constraints",
				"ShouldDefineCausedByAsWithdraw ShouldDefineCausedByAsErasure ShouldDefineCausedByAsRectification ShouldDefineCausedByAsPrivacyPolicy ShouldDefineCausedByAsRestriction" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(privacyPolicyEClass, source, new String[] { "UniquePolicyStatementName",
				"Tuple {\n\tmessage : String = \'PolicyStatement name is unique\',\n\tstatus : Boolean = \n\t\t\tself.policyStatements->forAll(st1:PolicyStatement,st2:PolicyStatement| st1.name = st2.name implies st1 = st2)\n}.status",
				"UniquePrincipalNamePerType",
				"Tuple {\n\tmessage : String = \'Principal name per type is unique\',\n\tstatus : Boolean = \n\t\tself.allPrincipals->forAll(pr1:Principal,pr2:Principal| \n\t\t\tif(pr1.type = pr2.type) then \n\t\t\tpr1.name = pr2.name implies pr1 = pr2\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n\t\t)\n}.status",
				"UniquePrivacyDataName",
				"Tuple {\n\tmessage : String = \'PrivacyData name is unique\',\n\tstatus : Boolean = \n\t\t\tself.allDatas->forAll(pd1:PrivacyData,pd2:PrivacyData| pd1.name = pd2.name implies pd1 = pd2)\n}.status",
				"UniqueSharedPrivacyDataName",
				"Tuple {\n\tmessage : String = \'SharedPrivacyData name is unique\',\n\tstatus : Boolean = \n\t\t\tself.allSharedPrivacyData->forAll(sd1:SharedPrivacyData,sd2:SharedPrivacyData| sd1.name = sd2.name implies sd1 = sd2)\n}.status",
				"UniqueServiceName",
				"Tuple {\n\tmessage : String = \'Service name is unique\',\n\tstatus : Boolean = \n\t\tself.allServices->forAll(service1:Service,service2:Service| service1.name = service2.name implies service1 = service2)\n}.status",
				"UniqueProviderName",
				"Tuple {\n\tmessage : String = \'Provider name is unique\',\n\tstatus : Boolean = \n\t\tself.allProviders->forAll(provider1:Provider,provider2:Provider| provider1.name = provider2.name implies provider1 = provider2)\n}.status",
				"UniqueDocumentName",
				"Tuple {\n\tmessage : String = \'Document name is unique\',\n\tstatus : Boolean = \n\t\tself.allDocuments->forAll(document1:Document,document2:Document| document1.name = document2.name implies document1 = document2)\n}.status",
				"UniqueConsentName",
				"Tuple {\n\tmessage : String = \'Consent name is unique\',\n\tstatus : Boolean = \n\t\tself.allConsents->forAll(consent1:Consent,consent2:Consent| consent1.name = consent2.name implies consent1 = consent2)\n}.status",
				"UniqueContractName",
				"Tuple {\n\tmessage : String = \'Contract name is unique\',\n\tstatus : Boolean = \n\t\tself.allContracts->forAll(contract1:Contract,contract2:Contract| contract1.name = contract2.name implies contract1 = contract2)\n}.status",
				"UniqueComplaintName",
				"Tuple {\n\tmessage : String = \'Complaint name is unique\',\n\tstatus : Boolean = \n\t\tself.allComplaints->forAll(complaint1:Complaint,complaint2:Complaint| complaint1.name = complaint2.name implies complaint1 = complaint2)\n}.status",
				"UniqueLocationPerType",
				"Tuple {\n\tmessage : String = \'Location name per type is unique\',\n\tstatus : Boolean = \n\t\tself.locations->forAll(loc1:Location,loc2:Location| \n\t\t\tif(loc1.type = loc2.type) then \n\t\t\t\tloc1.name = loc2.name implies loc1 = loc2\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n\t\t)\n}.status",
				"ProtectionControlShouldExistInConfiguration",
				"Tuple {\n\tmessage : String = \'Protection controls should be defined in configuration.\',\n\tstatus : Boolean = \n\t\t\tself.defaultProtectionControls->forAll(protectionControl:String|\n\t\t\t\tself.privacyPolicyHelper.isPolicyControlValid(protectionControl)\n\t\t\t)\n}.status",
				"OwnerShouldHaveDefinedInhabits",
				"Tuple {\n\tmessage : String = \'Based on Art 3\',\n\tstatus : Boolean = \n\t\t\tnot(self.owner = null) and not(self.owner.inhabits = null)\n}.status" });
		addAnnotation(policyStatementEClass, source, new String[] { "DateShouldBeDefinedForAccessAction",
				"Tuple {\n\tmessage : String = \'Date should be defined\',\n\tstatus : Boolean = \n\t\t\tdateShouldBeDefinedForType(Action::Access)\n}.status",
				"DateShouldBeDefinedForStoreAction",
				"Tuple {\n\tmessage : String = \'Date should be defined\',\n\tstatus : Boolean = \n\t\t\tdateShouldBeDefinedForType(Action::Store)\n}.status",
				"WhereShouldBeDefinedForTransferAction",
				"Tuple {\n\tmessage : String = \'Where should be defined\',\n\tstatus : Boolean = \n\t\t\tif(not(self.what = null) and self.what.actions->exists(action| action = Action::Transfer)) then\n\t\t\t\t\tnot(self.where = null)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"CourtApprovalOrLegalProvisionIsNeededForPublicInterestPurpose",
				"Tuple {\n\tmessage : String = \'Based on Art6(1)(e) and Art6(3)\',\n\tstatus : Boolean = \n\t\t\tdocumentIsNeededForPurpose(DocumentType::CourtApproval,ProcessingReason::PublicInterest) or\n\t\t\tdocumentIsNeededForPurpose(DocumentType::LegalProvision,ProcessingReason::PublicInterest)\n}.status",
				"ControllerApprovalIsNeededForLegitimateInterestsPurpose",
				"Tuple {\n\tmessage : String = \'Based on Art6(1)(f)\',\n\tstatus : Boolean = \n\t\t\tdocumentIsNeededForPurpose(DocumentType::ControllerApproval,ProcessingReason::LegitimateInterests)\n}.status",
				"ControllerApprovalIsNeededForProtectTheVitalInterestsOfTheDataSubjectPurpose",
				"Tuple {\n\tmessage : String = \'Based on Art6(1)(d)\',\n\tstatus : Boolean = \n\t\t\tdocumentIsNeededForPurpose(DocumentType::ControllerApproval,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject)\n}.status",
				"StopProcessingPurposeForActionStopProcessing",
				"\n\t\t\tif(not(self.what.actions->exists(act| act = Action::StopProcessing))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tself.hasProcessingReason(ProcessingReason::StopProcessing)\n\t\t\tendif",
				"ExpiredDocument",
				"\n\t\t\tif(self.how = null or self.when = null or not(self.how.documents->notEmpty())) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tself.how.documents->forAll(document|\n\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, document.startDate))\n\t\t\t\t\tand\n\t\t\t\t\t(document.terminationDate = null or self.processingEndsBy(document.terminationDate))\n\t\t\t\t)\n\t\t\tendif",
				"MissingConsentForCollecting",
				"Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or not(self.what.actions->exists(action| action = Action::Collecting))) then\n\t\t\t\ttrue\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::LegalObligation)) then\n\t\t\t\ttrue\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::PublicInterest)) then\n\t\t\t\tnot(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::CourtApproval or doc.documentType = DocumentType::LegalProvision)\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::LegitimateInterests) or\n\t\t\t\tself.hasProcessingReason(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject)) then\n\t\t\t\tnot(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::ControllerApproval)\n\t\t\telse if(self.hasProcessingReason(ProcessingReason::ContractPerformance)) then\n\t\t\t\ttrue\n\t\t\telse if(self.whose.type = PrincipalType::NaturalPerson and self.whose.age < PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\tnot(self.how = null) and not(self.how.consent = null) and self.whose.responsiblePersons->exists(person| self.how.consent.providedBy = person)\n\t\t\telse \n\t\t\t\tnot(self.how = null) and not(self.how.consent = null) and (self.how.consent.providedBy = self.whose or self.whose.responsiblePersons->exists(person| self.how.consent.providedBy = person))\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n\t\t\tendif\n}.status",
				"UndefinedPurposeForActionOrUserDoesNotHavePermission",
				"Tuple {\n\tmessage : String = \'Based on Art6 and Art9\',\n\tstatus : Boolean = \n\t\tif(self.whose = null or self.when = null or self.what.actions->exists(act| act = Action::Collecting or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction)) then\n\t\t\ttrue\n\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\tself.what.datas->forAll(data|\n\t\t\t\tlet statements = privacyPolicy.policyStatements->select(st| \n\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose \n\t\t\t\t\tand st.what.actions->exists(act| act = Action::Collecting) and st.what.datas->exists(d| d = data))\n\t\t\t\tin \n\t\t\t\tif(statements->isEmpty()) then \n\t\t\t\t\ttrue\n\t\t\t\telse if(self.why = null) then\n\t\t\t\t\tfalse\n\t\t\t\telse\n\t\t\t\t\tstatements->exists(st|\n\t\t\t\t\t\t(privacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when) or\n\t\t\t\t\t\t\t((self.what.actions->exists(act| act = Action::Erasure) or self.isResearchWithSafeguards()) and privacyPolicy.privacyPolicyHelper.hasDefinedEnd(st.when) and\n\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, privacyPolicy.privacyPolicyHelper.endOfTime(st.when)))))\n\t\t\t\t\t\tand (not(st.whom = null) and (self.who.equals(st.whom) or st.whom.equals(self.who) \n\t\t\t\t\t\t\tor self.who.equals(st.whose) or st.whose.responsiblePersons->exists(responsiblePerson| responsiblePerson = self.who)))\n\t\t\t\t\t\tand (let reasons = Sequence{ProcessingReason::PublicInterest, ProcessingReason::LegitimateInterests, ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance, ProcessingReason::PublicHealth,\n\t\t\t\t\t\t\t\tProcessingReason::Research, ProcessingReason::StatisticalPurposes} in\n\t\t\t\t\t\t\tself.why.allPurposes()->exists(p| reasons->includes(p.processingReason)) or\n\t\t\t\t\t\t\t(not(st.why = null) and self.why.allPurposes()->forAll(p| st.why.isValid(p))))\n\t\t\t\t\t)\n\t\t\t\tendif\n\t\t\t\tendif\n\t\t\t)\n\t\tendif\n}.status",
				"ExpiredConsent",
				"Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.when = null or self.what.actions->exists(act| act = Action::Collecting or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tself.what.datas->forAll(data |\n\t\t\t\t\tlet statements = privacyPolicy.policyStatements->select(st| \n\t\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose and \n\t\t\t\t\t\t(self.who.equals(st.who) or (not(st.who = null) and st.who.equals(self.who)) or \n\t\t\t\t\t\t(not(st.whom = null) and (self.who.equals(st.whom) or st.whom.equals(self.who)))) and \n\t\t\t\t\t\tst.what.actions->exists(act| act = Action::Collecting) and st.what.datas->exists(d| d = data))\n\t\t\t\t\t\tin \n\t\t\t\t\t\tlet overlapping = statements->select(st| privacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when)) in\n\t\t\t\t\t\tif(overlapping->isEmpty()) then\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\toverlapping->exists(st|\n\t\t\t\t\t\t\t\t\tif(self.why = null \n\t\t\t\t\t\t\t\t\t\tor \n\t\t\t\t\t\t\t\t\t\tlet reasons = Sequence{ProcessingReason::PublicInterest,ProcessingReason::LegitimateInterests,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\t\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\t\t\t\t\t\t\t\t\tself.why.allPurposes()->exists(p| reasons->includes(p.processingReason))) then\n\t\t\t\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\t\t\t\telse\n\t\t\t\t\t\t\t\t\t\tnot(st.how = null) and not(st.how.consent = null) and\n\t\t\t\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, st.how.consent.startDate)) and\n\t\t\t\t\t\t\t\t\t\t(st.how.consent.terminationDate = null or self.processingOfDataEndsBy(data, st.how.consent.terminationDate))\n\t\t\t\t\t\t\t\t\tendif\n\t\t\t\t\t\t\t)\n\t\t\t\t\t\tendif\n\t\t\t\t)\n\t\t\tendif\n}.status",
				"ExpiredConsentForCollecting",
				"Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.when = null or not(self.what.actions->exists(act| act = Action::Collecting)) or self.how = null or self.how.consent = null) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tif(self.why = null \n\t\t\t\t\tor \n\t\t\t\t\tlet reasons = Sequence{ProcessingReason::PublicInterest,ProcessingReason::LegitimateInterests,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\t\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\t\t\t\tself.why.allPurposes()->exists(p| reasons->includes(p.processingReason))) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, self.how.consent.startDate))\n\t\t\t\t\tand\n\t\t\t\t\t(self.how.consent.terminationDate = null or self.processingEndsBy(self.how.consent.terminationDate))\n\t\t\t\tendif\n\t\t\tendif\n}.status",
				"WithdrawnConsent",
				"Tuple {\n\tmessage : String = \'Based on Art7\',\n\tstatus : Boolean = \n\t\tif(self.whose = null or self.when = null or self.what.actions->exists(act| act = Action::Collecting or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction or act = Action::Erasure)) then\n\t\t\ttrue\n\t\telse if(self.why = null \n\t\t\tor \n\t\t\tlet reasons = Sequence{ProcessingReason::PublicInterest,ProcessingReason::LegitimateInterests,ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\tself.why.allPurposes()->exists(p| reasons->includes(p.processingReason))\n\t\t\t) then\n\t\t\ttrue\n\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\tself.what.datas->forAll(data|\n\t\t\t\tlet statements = privacyPolicy.policyStatements->select(st: PolicyStatement| \n\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose and \n\t\t\t\t\t(self.who.equals(st.who) or (not(st.who = null) and st.who.equals(self.who)) or \n\t\t\t\t\t(not(st.whom = null) and (self.who.equals(st.whom) or st.whom.equals(self.who)))) and \n\t\t\t\t\tst.what.actions->exists(act| act = Action::Collecting) and st.what.datas->exists(d| d = data) and\n\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when))\n\t\t\t\tin \n\t\t\t\tlet consentStatements = statements->select(st| not(st.how = null) and not(st.how.consent = null)) in\n\t\t\t\tconsentStatements->isEmpty() or\n\t\t\t\tconsentStatements->exists(st|\n\t\t\t\t\tnot(privacyPolicy.allComplaints->exists(complaint| complaint.action.oclIsTypeOf(Withdraw) and \n\t\t\t\t\t\tlet withdrawal : Withdraw = complaint.action.oclAsType(Withdraw) in\n\t\t\t\t\t\twithdrawal.subject = st.how.consent and\n\t\t\t\t\t\tif(self.when.oclIsKindOf(TimeStatement) and (self.when.oclAsType(TimeStatement).preposition = TimePreposition::from or\n\t\t\t\t\t\t\tself.when.oclAsType(TimeStatement).preposition = TimePreposition::after)) then\n\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.isDateBeforeInterval(self.when, complaint.when) or\n\t\t\t\t\t\t\t(privacyPolicy.privacyPolicyHelper.isDateInInterval(self.when, complaint.when) and\n\t\t\t\t\t\t\tnot(privacyPolicy.policyStatements->exists(stopStatement| \n\t\t\t\t\t\t\t\tnot(stopStatement.when = null) and\n\t\t\t\t\t\t\t\tstopStatement.what.actions->exists(act| act = Action::StopProcessing) and \n\t\t\t\t\t\t\t\tstopStatement.what.datas->exists(d| d = data) and not(stopStatement.causedBy = null) and \n\t\t\t\t\t\t\t\tstopStatement.causedBy.action = withdrawal and\n\t\t\t\t\t\t\t\tself.processingOfDataEndsBy(data, privacyPolicy.privacyPolicyHelper.endOfTime(stopStatement.when)))))\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(self.when, complaint.when)\n\t\t\t\t\t\tendif\n\t\t\t\t\t))\n\t\t\t\t)\n\t\t\t)\n\t\tendif\n\t\tendif\n}.status",
				"JuvenileDataShouldBeUsedWithDocumentOfTypeChildCustodyProvidedByResponsiblePerson",
				"Tuple {\n\tmessage : String = \'Based on Art8 and national law\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions->exists(action| action = Action::Collecting)) or\n\t\t\t\tself.how = null or self.how.consent = null) then\n\t\t\t\ttrue\n\t\t\telse if(self.whose.type = PrincipalType::NaturalPerson and self.whose.age < PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\tif(self.how = null or self.whose.responsiblePersons->isEmpty() or self.how.documents->isEmpty() or \n\t\t\t\t\tnot(self.how.documents->exists(document| document.documentType = DocumentType::ChildCustody and self.whose.responsiblePersons->exists(p|p=document.providedBy)))\n\t\t\t\t) then \n\t\t\t\t\tfalse\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\t\tendif\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n\t\t\tendif\n}.status",
				"ProcessingOfSpecialCategories",
				"Tuple {\n\tmessage : String = \'Based on Art9\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or self.what.actions->exists(action | action = Action::StopProcessing or action = Action::RestrictProcessing or action = Action::LiftRestriction or action = Action::Erasure)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tself.what.datas->forAll(data| \n\t\t\t\tlet specialCategories : Sequence(DataType) = Sequence{DataType::Biometric, DataType::Genetic, DataType::Health, DataType::PoliticalOpinion, \n\t\t\t\t\tDataType::RacialOrEthnicOrigin, DataType::Beliefs, DataType::Religious, DataType::SexLife, DataType::TradeUnionMembership\n\t\t\t\t} in\n\t\t\t\tif(specialCategories->includes(data.privacydata.type)) then\n\t\t\t\t\tself.hasExplicitConsentFor(data)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::ExercisingSpecificRights)\n\t\t\t\t\tor (not(self.why = null) and self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\t\tSequence{ProcessingReasonSubtype::PhysicallyIncapable, ProcessingReasonSubtype::LegallyIncapable}))\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::PublicInterest)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::PublicHealth)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::Research)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::StatisticalPurposes)\n\t\t\t\t\tor (self.hasProcessingReason(ProcessingReason::NotForProfitBodyActivity) and not(self.whose = null) and\n\t\t\t\t\t\t(let owner : Principal = PrivacyPolicy.allInstances()->asSequence()->first().owner in not(owner = null) and owner.equals(self.whose)))\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::HealthCare)\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::LegalClaims)\n\t\t\t\t\tor data.origin = DataOrigin::MadePublicByDataSubject\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\t\tendif\n\t\t\t)\n\t\t\tendif\n}.status",
				"SubjectShouldBeNotifiedAboutCollecting",
				"Tuple {\n\tmessage : String = \'Based on Art14\',\n\tstatus : Boolean = \n\t\t\tif(not(self.what = null) and self.what.actions->exists(action| action = Action::Collecting) and self.what.datas->exists(data| data.origin <> DataOrigin::DataSubject)) then\n\t\t\t\tif((((not(self.why = null) and \n\t\t\t\t(self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::PublicInterest,Sequence{ProcessingReasonSubtype::None}) or\n\t\t\t\t\tself.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::Research,Sequence{ProcessingReasonSubtype::Statistical, \n\t\t\t\t\t\tProcessingReasonSubtype::Historical,ProcessingReasonSubtype::Scientific})))\n\t\t\t\t\tor self.hasProcessingReason(ProcessingReason::StatisticalPurposes))\n\t\t\t\t\tand not(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::ControllerApproval))\n\t\t\t\t\tor (not(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::LegalProvision))\n\t\t\t\t)then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t\tprivacyPolicy.notifications->exists(notification| notification.type = NotificationType::DataCollecting \n\t\t\t\t\t\tand self.informsDataSubject(notification) and\n\t\t\t\t\t\t(notification.causedBy = self or\n\t\t\t\t\t\t(not(notification.when = null) and notification.causedBy.oclIsKindOf(PolicyStatement) and not(self.why = null) and\n\t\t\t\t\t\t\tlet earlier : PolicyStatement = notification.causedBy.oclAsType(PolicyStatement) in\n\t\t\t\t\t\t\tnot(earlier.whose = null) and earlier.whose = self.whose and not(earlier.what = null) and not(earlier.why = null) and\n\t\t\t\t\t\t\tearlier.what.actions->exists(action| action = Action::Collecting) and\n\t\t\t\t\t\t\tearlier.what.datas->includesAll(self.what.datas->select(data| data.origin <> DataOrigin::DataSubject)) and\n\t\t\t\t\t\t\tearlier.why.allPurposes()->collect(p| p.processingReason)->includesAll(self.why.allPurposes()->collect(p| p.processingReason)) and\n\t\t\t\t\t\t\t(self.when = null or privacyPolicy.privacyPolicyHelper.areDatesOverlap(self.when, notification.when))))\n\t\t\t\t\t)\n\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"SubjectShouldBeNotifiedAboutTransferToThirdCountry",
				"Tuple {\n\tmessage : String = \'Based on Art13(1)(f) and Art14(1)(f)\',\n\tstatus : Boolean = \n\t\t\tif(self.isTransferToThirdCountry()) then\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t\tprivacyPolicy.notifications->exists(notification| notification.type = NotificationType::ThirdPartyTransfer \n\t\t\t\t\t\tand notification.causedBy = self and self.informsDataSubject(notification) and\n\t\t\t\t\t\t(self.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, notification.when)))\n\t\t\t\t\t)\n\t\t\t\t\tor\n\t\t\t\t\t(not(self.whose = null) and\n\t\t\t\t\tnot(self.what.actions->exists(act| act = Action::Transfer) and not(self.where = null) and not(self.where.destination = null)) and\n\t\t\t\t\tself.what.providers->select(p| not(p.located = null) and not(privacyPolicy.privacyPolicyHelper.isInEEA(p.located)))->forAll(p|\n\t\t\t\t\t\tprivacyPolicy.notifications->exists(notification| notification.type = NotificationType::ThirdPartyTransfer\n\t\t\t\t\t\t\tand not(notification.causedBy = null) and notification.causedBy.oclIsKindOf(PolicyStatement) and self.informsDataSubject(notification) and\n\t\t\t\t\t\t\t(let statement : PolicyStatement = notification.causedBy.oclAsType(PolicyStatement) in\n\t\t\t\t\t\t\t\tstatement.whose = self.whose and not(statement.what = null) and statement.what.providers->includes(p) and\n\t\t\t\t\t\t\t\tstatement.what.datas->includesAll(self.what.datas)) and\n\t\t\t\t\t\t\t(self.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, notification.when))))))\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"CausedByShouldBeDefinedForRectificationAction",
				"Tuple {\n\tmessage : String = \'Based on Art16\',\n\tstatus : Boolean = \n\t\t\tcausedByShouldBeDefinedForType(Action::Rectification)\n}.status",
				"SubjectShouldBeNotifiedAboutExecutedErasure",
				"Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(what.actions->exists(action| action = Action::Erasure) and not(self.causedBy = null)) then\n\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\t\tnotification.type = NotificationType::ExecutedErasure and\n\t\t\t\t\t\tself.informsDataSubject(notification)\n\t\t\t\t\t)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"SubjectShouldBeNotifiedAboutExecutedRectification",
				"Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(what.actions->exists(action| action = Action::Rectification)) then\n\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\t\tnotification.type = NotificationType::ExecutedRectification and\n\t\t\t\t\t\tself.informsDataSubject(notification)\n\t\t\t\t\t)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"WhomShouldBeDefinedForTransfer",
				"Tuple {\n\tmessage : String = \'Based on Arts 44-50\',\n\tstatus : Boolean = \n\t\t\tif(not(self.what = null) and self.what.actions->exists(action| action = Action::Transfer)) then\n\t\t\t\t\tnot(self.whom = null)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"MissingConsentOrContractForDataPortability",
				"Tuple {\n\tmessage : String = \'Based on Art20 and Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions->exists(action| action = Action::DataPortability))) then\n\t\t\t\ttrue\n\t\t\telse if(not(self.what.datas->forAll(d| d.origin = DataOrigin::DataSubject))) then\n\t\t\t\tfalse\n\t\t\telse\n\t\t\t\tself.what.datas->forAll(data| self.isBasedOnConsentOrContract(data))\n\t\t\tendif\n\t\t\tendif\n}.status",
				"SubjectShouldBeNotifiedAboutStopProcessing",
				"Tuple {\n\tmessage : String = \'Based on Art12 and Art21\',\n\tstatus : Boolean = \n\t\t\tif(what.actions->exists(action| action = Action::StopProcessing) and not(self.causedBy = null) and\n\t\t\t\tnot(self.causedBy.action.oclIsKindOf(Withdraw))) then\n\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().notifications->exists(notification| notification.type = NotificationType::StopProcessing and \n\t\t\t\t\t\tnotification.causedBy = self and self.informsDataSubject(notification)\n\t\t\t\t\t)\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"CausedByShouldBeDefinedForStopProcessingAction",
				"Tuple {\n\tmessage : String = \'Based on Art21\',\n\tstatus : Boolean = \n\t\t\tcausedByShouldBeDefinedForType(Action::StopProcessing)\n}.status",
				"MissingConsentOrTransferCertificate",
				"Tuple {\n\tmessage : String = \'Based on Art45, Art46, Art47 and Art49(1)\',\n\tstatus : Boolean = \n\t\t\tif(not(self.isTransferToThirdCountry())) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\t(not(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::TransferCertificate)) or\n\t\t\t\t(not(self.how = null) and not(self.how.consent = null) and self.how.consent.type = ConsentType::Explicit and not(self.whose = null) and\n\t\t\t\t\t(self.how.consent.providedBy = self.whose or self.whose.responsiblePersons->includes(self.how.consent.providedBy))) or\n\t\t\t\t(self.hasProcessingReason(ProcessingReason::ContractPerformance) and self.isContractProvidedBySubject()) or\n\t\t\t\tself.hasProcessingReason(ProcessingReason::LegalClaims) or\n\t\t\t\t(not(self.why = null) and\n\t\t\t\t((self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::PublicInterest, Sequence{ProcessingReasonSubtype::Prevention, ProcessingReasonSubtype::Investigation, ProcessingReasonSubtype::Detection,\n\t\t\t\t\tProcessingReasonSubtype::Prosecution, ProcessingReasonSubtype::PreventionOfThreats, ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other}) and\n\t\t\t\t\tnot(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::LegalProvision)) or\n\t\t\t\tself.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject, Sequence{ProcessingReasonSubtype::PhysicallyIncapable,\n\t\t\t\t\tProcessingReasonSubtype::LegallyIncapable}))) or\n\t\t\t\t(not(self.what.actions->exists(act| act = Action::Transfer) and not(self.where = null) and not(self.where.destination = null)) and\n\t\t\t\t(let privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tself.what.providers->select(p| not(p.located = null) and not(privacyPolicy.privacyPolicyHelper.isInEEA(p.located)))->forAll(p|\n\t\t\t\t\tprivacyPolicy.allContracts->exists(contract| contract.provider = p and\n\t\t\t\t\t\t(self.when = null or (not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, contract.startDate)) and\n\t\t\t\t\t\t(contract.terminationDate = null or self.processingEndsBy(contract.terminationDate)))) and\n\t\t\t\t\t\tcontract.documents->exists(doc| doc.documentType = DocumentType::TransferCertificate and\n\t\t\t\t\t\t\t(self.when = null or (not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, doc.startDate)) and\n\t\t\t\t\t\t\t(doc.terminationDate = null or self.processingEndsBy(doc.terminationDate)))))))))\n\t\t\tendif\n}.status",
				"MissingContractForContractPerformance",
				"Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or not(self.hasProcessingReason(ProcessingReason::ContractPerformance))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tself.isContractProvidedBySubject()\n\t\t\tendif\n}.status",
				"ExpiredContract",
				"Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(not(self.hasProcessingReason(ProcessingReason::ContractPerformance)) or self.when = null or self.how = null or self.how.contract = null) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t(self.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::ContractPerformance, Sequence{ProcessingReasonSubtype::PreContractual}) or\n\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, self.how.contract.startDate)))\n\t\t\t\tand\n\t\t\t\t(self.how.contract.terminationDate = null or self.processingEndsBy(self.how.contract.terminationDate))\n\t\t\tendif\n}.status",
				"LegalProvisionIsNeededForLegalObligationPurpose",
				"Tuple {\n\tmessage : String = \'Based on Art6\',\n\tstatus : Boolean = \n\t\t\tif(not(self.hasProcessingReason(ProcessingReason::LegalObligation))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tnot(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::LegalProvision)\n\t\t\tendif\n}.status",
				"ProcessingAfterErasureDate",
				"Tuple {\n\tmessage : String = \'Based on Art5\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or self.when = null or\n\t\t\t\tself.what.actions->exists(act| act = Action::Collecting) or\n\t\t\t\tself.what.actions->forAll(act| act = Action::Erasure or act = Action::StopProcessing or act = Action::RestrictProcessing or act = Action::LiftRestriction) or\n\t\t\t\tself.isResearchWithSafeguards()) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tself.what.datas->forAll(data |\n\t\t\t\t\tlet collectingStatements : Sequence(PolicyStatement) = privacyPolicy.policyStatements->select(st|\n\t\t\t\t\t\tnot(st.whose = null) and st.whose = self.whose and not(st.what = null) and not(st.when = null) and\n\t\t\t\t\t\tst.what.actions->exists(act| act = Action::Collecting) and st.what.datas->exists(d| d = data) and\n\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when))->asSequence() in\n\t\t\t\t\t\tcollectingStatements->isEmpty() or\n\t\t\t\t\t\tcollectingStatements->exists(st| not(privacyPolicy.privacyPolicyHelper.hasDefinedEnd(st.when)) or\n\t\t\t\t\t\t\tself.processingOfDataEndsBy(data, privacyPolicy.privacyPolicyHelper.endOfTime(st.when)))\n\t\t\t\t)\n\t\t\tendif\n}.status",
				"ProcessingOfCriminalConvictionData",
				"Tuple {\n\tmessage : String = \'Based on Art10\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or self.what.actions->exists(action | action = Action::StopProcessing or action = Action::RestrictProcessing or action = Action::LiftRestriction or action = Action::Erasure) or\n\t\t\t\tnot(self.what.datas->exists(data| data.privacydata.type = DataType::Judicial))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\t(self.hasProcessingReason(ProcessingReason::PublicInterest) and not(self.how = null) and\n\t\t\t\t\tself.how.documents->exists(doc| doc.documentType = DocumentType::CourtApproval))\n\t\t\t\tor\n\t\t\t\t(not(self.how = null) and self.how.documents->exists(doc| doc.documentType = DocumentType::LegalProvision))\n\t\t\tendif\n}.status",
				"NotForProfitBodyDataShouldNotBeTransferred",
				"Tuple {\n\tmessage : String = \'Based on Art9\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or not(self.hasProcessingReason(ProcessingReason::NotForProfitBodyActivity)) or\n\t\t\t\tnot(self.what.actions->exists(action| action = Action::Transfer))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet owner : Principal = PrivacyPolicy.allInstances()->asSequence()->first().owner in\n\t\t\t\t(not(self.whom = null) and not(owner = null) and owner.equals(self.whom)) or\n\t\t\t\tself.what.datas->forAll(data| self.hasExplicitConsentFor(data))\n\t\t\tendif\n}.status",
				"CausedByAndDateShouldBeDefinedForRestriction",
				"Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tcausedByShouldBeDefinedForType(Action::RestrictProcessing) and causedByShouldBeDefinedForType(Action::LiftRestriction) and\n\t\t\tdateShouldBeDefinedForType(Action::RestrictProcessing) and dateShouldBeDefinedForType(Action::LiftRestriction)\n}.status",
				"ProcessingDuringRestriction",
				"Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or self.when = null or\n\t\t\t\tself.what.actions->forAll(act| act = Action::Store or act = Action::Rectification or act = Action::StopProcessing or\n\t\t\t\t\tact = Action::RestrictProcessing or act = Action::LiftRestriction or\n\t\t\t\t\t(act = Action::Erasure and not(self.causedBy = null) and\n\t\t\t\t\t\t(self.causedBy.who = self.whose or self.whose.responsiblePersons->includes(self.causedBy.who)) and\n\t\t\t\t\t\tself.causedBy.action.oclIsKindOf(ComplaintBasedOnData) and\n\t\t\t\t\t\tself.causedBy.action.oclAsType(ComplaintBasedOnData).type = ComplaintBasedOnDataType::Erasure)) or\n\t\t\t\t(not(self.how = null) and not(self.how.consent = null) and\n\t\t\t\t\t(self.how.consent.providedBy = self.whose or self.whose.responsiblePersons->includes(self.how.consent.providedBy))) or\n\t\t\t\t(self.hasProcessingReason(ProcessingReason::PublicInterest) and not(self.how = null) and\n\t\t\t\t\tself.how.documents->exists(doc| doc.documentType = DocumentType::LegalProvision)) or\n\t\t\t\tself.hasProcessingReason(ProcessingReason::LegalClaims)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tprivacyPolicy.policyStatements->select(restriction|\n\t\t\t\t\tnot(restriction.what = null) and not(restriction.when = null) and not(restriction.causedBy = null) and\n\t\t\t\t\trestriction.what.actions->exists(act| act = Action::RestrictProcessing) and restriction.whose = self.whose and\n\t\t\t\t\trestriction.what.datas->exists(d| self.what.datas->exists(sd| sd.privacydata = d.privacydata)))\n\t\t\t\t->forAll(restriction|\n\t\t\t\t\tnot(self.what.datas->exists(sd| restriction.what.datas->exists(d| d.privacydata = sd.privacydata) and\n\t\t\t\t\t\tnot(self.processingOfDataEndsBy(sd, privacyPolicy.privacyPolicyHelper.endOfTime(restriction.when))))) or\n\t\t\t\t\tprivacyPolicy.policyStatements->exists(lift|\n\t\t\t\t\t\tnot(lift.what = null) and not(lift.when = null) and lift.what.actions->exists(act| act = Action::LiftRestriction) and\n\t\t\t\t\t\tlift.causedBy = restriction.causedBy and\n\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, privacyPolicy.privacyPolicyHelper.endOfTime(lift.when)))))\n\t\t\tendif\n}.status",
				"SubjectShouldBeNotifiedBeforeLiftingRestriction",
				"Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or not(self.what.actions->exists(act| act = Action::LiftRestriction))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tprivacyPolicy.notifications->exists(notification| notification.type = NotificationType::RestrictionLifted and\n\t\t\t\t\tnotification.causedBy = self and self.informsDataSubject(notification) and not(notification.when = null) and\n\t\t\t\t\t(self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateAfterInterval(self.when, notification.when))))\n\t\t\tendif\n}.status",
				"RestrictionShouldNotBeLiftedBeforeObjectionDecision",
				"Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions->exists(act| act = Action::LiftRestriction))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tnot(privacyPolicy.allComplaints->exists(c| c.action.oclIsKindOf(ComplaintBasedOnAction) and\n\t\t\t\t\tlet objection : ComplaintBasedOnAction = c.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\t\t\tobjection.type = ComplaintBasedOnActionType::Objection and\n\t\t\t\t\t\tnot(objection.statement = null) and objection.statement.whose = self.whose and not(objection.statement.what = null) and\n\t\t\t\t\t\tobjection.statement.what.datas->exists(d| self.what.datas->exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t\t(self.when = null or c.when = null or not(c.when > privacyPolicy.privacyPolicyHelper.endOfTime(self.when))) and\n\t\t\t\t\t\tnot(not(objection.denialReason = null) and\n\t\t\t\t\t\t\t(self.when = null or not(objection.denialReason.when > privacyPolicy.privacyPolicyHelper.endOfTime(self.when)))) and\n\t\t\t\t\t\tnot(privacyPolicy.policyStatements->exists(stop| not(stop.what = null) and\n\t\t\t\t\t\t\tstop.what.actions->exists(a| a = Action::StopProcessing) and stop.causedBy = c and\n\t\t\t\t\t\t\t(self.when = null or stop.when = null or\n\t\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(stop.when, privacyPolicy.privacyPolicyHelper.endOfTime(self.when))))))))\n\t\t\tendif\n}.status",
				"DateShouldBeDefinedForCollectingAction",
				"Tuple {\n\tmessage : String = \'Date should be defined\',\n\tstatus : Boolean = \n\t\t\tdateShouldBeDefinedForType(Action::Collecting)\n}.status",
				"RecipientsShouldBeNotifiedAboutExecutedErasure",
				"Tuple {\n\tmessage : String = \'Based on Art19\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions->exists(act| act = Action::Erasure))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tprivacyPolicy.policyStatements->select(tr| not(tr.what = null) and\n\t\t\t\t\ttr.what.actions->exists(act| act = Action::Transfer) and\n\t\t\t\t\tnot(tr.whose = null) and tr.whose = self.whose and not(tr.whom = null) and\n\t\t\t\t\ttr.what.datas->exists(d| self.what.datas->exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t(tr.when = null or self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateBeforeInterval(tr.when, privacyPolicy.privacyPolicyHelper.endOfTime(self.when)))))\n\t\t\t\t->forAll(tr| privacyPolicy.notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\tnotification.type = NotificationType::ExecutedErasure and notification.receivers->includes(tr.whom)))\n\t\t\tendif\n}.status",
				"RecipientsShouldBeNotifiedAboutExecutedRectification",
				"Tuple {\n\tmessage : String = \'Based on Art19\',\n\tstatus : Boolean = \n\t\t\tif(self.whose = null or self.what = null or not(self.what.actions->exists(act| act = Action::Rectification))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tprivacyPolicy.policyStatements->select(tr| not(tr.what = null) and\n\t\t\t\t\ttr.what.actions->exists(act| act = Action::Transfer) and\n\t\t\t\t\tnot(tr.whose = null) and tr.whose = self.whose and not(tr.whom = null) and\n\t\t\t\t\ttr.what.datas->exists(d| self.what.datas->exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t(tr.when = null or self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateBeforeInterval(tr.when, privacyPolicy.privacyPolicyHelper.endOfTime(self.when)))))\n\t\t\t\t->forAll(tr| privacyPolicy.notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\tnotification.type = NotificationType::ExecutedRectification and notification.receivers->includes(tr.whom)))\n\t\t\tendif\n}.status",
				"MissingContractWithProcessor",
				"Tuple {\n\tmessage : String = \'Based on Art28\',\n\tstatus : Boolean = \n\t\t\tif(self.what = null or self.what.providers->isEmpty()) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tself.what.providers->forAll(p| privacyPolicy.allContracts->exists(contract| contract.provider = p and\n\t\t\t\t\t(self.when = null or (not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(self.when, contract.startDate)) and\n\t\t\t\t\t(contract.terminationDate = null or self.processingEndsBy(contract.terminationDate))))))\n\t\t\tendif\n}.status" });
		addAnnotation(getPolicyStatement__DateShouldBeDefinedForType__Action(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.what = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tif(self.what.actions->exists(act| act = actionType)) then\n\t\t\t\t\t\t\tnot(self.when = null)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__CausedByShouldBeDefinedForType__Action(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.what = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tif(self.what.actions->exists(act| act = actionType)) then\n\t\t\t\t\t\t\tnot(self.causedBy = null)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__DocumentIsNeededForPurpose__DocumentType_ProcessingReason(), source,
				new String[] { "body",
						"\n\t\t\t\t\tif(self.what = null or self.why = null or self.what.actions->exists(act| act = Action::Collecting)) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse if(self.hasProcessingReason(processingReason)) then\n\t\t\t\t\t\tnot(self.how = null) and self.how.documents->exists(doc| doc.documentType = documentType)\n\t\t\t\t\telse\n\t\t\t\t\t\ttrue\n\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__HasProcessingReason__ProcessingReason(), source, new String[] { "body",
				"\n\t\t\t\t\tnot(self.why = null) and self.why.allPurposes()->exists(p| p.processingReason = processingReason)" });
		addAnnotation(getPolicyStatement__IsContractProvidedBySubject(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.whose = null or self.how = null or self.how.contract = null) then\n\t\t\t\t\t\tfalse\n\t\t\t\t\telse if(self.whose.type = PrincipalType::NaturalPerson and self.whose.age < PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\t\t\tself.whose.responsiblePersons->exists(person| self.how.contract.providedBy = person)\n\t\t\t\t\telse\n\t\t\t\t\t\tself.how.contract.providedBy = self.whose or self.whose.responsiblePersons->exists(person| self.how.contract.providedBy = person)\n\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__ProcessingOfDataEndsBy__SharedPrivacyData_Date(), source, new String[] {
				"body",
				"\n\t\t\t\t\tif(self.when = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t\t\tif(self.when.oclIsKindOf(TimeStatement) and\n\t\t\t\t\t\t\t(self.when.oclAsType(TimeStatement).preposition = TimePreposition::from or self.when.oclAsType(TimeStatement).preposition = TimePreposition::after)) then\n\t\t\t\t\t\t\t(not(self.what = null) and self.what.actions->exists(act| act = Action::Collecting)) or\n\t\t\t\t\t\t\tprivacyPolicy.policyStatements->exists(stop| not(stop.whose = null) and stop.whose = self.whose and\n\t\t\t\t\t\t\t\tnot(stop.what = null) and not(stop.when = null) and\n\t\t\t\t\t\t\t\tstop.what.actions->exists(act| act = Action::StopProcessing or act = Action::Erasure) and\n\t\t\t\t\t\t\t\tstop.what.datas->exists(d| d = data) and\n\t\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.doesIntervalStartBeforeInterval(self.when, stop.when) and\n\t\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(stop.when, date)))\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(self.when, date))\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__ProcessingEndsBy__Date(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.what = null or self.what.datas->isEmpty()) then\n\t\t\t\t\t\tself.when = null or not(PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.doesTimeEndAfterDate(self.when, date))\n\t\t\t\t\telse\n\t\t\t\t\t\tself.what.datas->forAll(data| self.processingOfDataEndsBy(data, date))\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__HasExplicitConsentFor__SharedPrivacyData(), source, new String[] { "body",
				"\n\t\t\t\t\tif(not(self.how = null) and not(self.how.consent = null) and self.how.consent.type = ConsentType::Explicit) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse if(self.whose = null or self.what = null or self.when = null or self.why = null or\n\t\t\t\t\t\tself.what.actions->exists(act| act = Action::Collecting)) then\n\t\t\t\t\t\tfalse\n\t\t\t\t\telse\n\t\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t\t\tlet lawfulBases : Sequence(ProcessingReason) = Sequence{ProcessingReason::PublicInterest, ProcessingReason::LegitimateInterests,\n\t\t\t\t\t\t\tProcessingReason::ProtectTheVitalInterestsOfTheDataSubject, ProcessingReason::LegalObligation, ProcessingReason::ContractPerformance} in\n\t\t\t\t\t\tprivacyPolicy.policyStatements->exists(st| not(st.whose = null) and st.whose = self.whose and\n\t\t\t\t\t\t\tnot(st.what = null) and not(st.when = null) and not(st.why = null) and\n\t\t\t\t\t\t\tst.what.actions->exists(act| act = Action::Collecting) and st.what.datas->exists(d| d = data) and\n\t\t\t\t\t\t\tnot(st.how = null) and not(st.how.consent = null) and st.how.consent.type = ConsentType::Explicit and\n\t\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when) and\n\t\t\t\t\t\t\tself.why.allPurposes()->forAll(p| lawfulBases->includes(p.processingReason) or st.why.isValid(p)))\n\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPolicyStatement__InformsDataSubject__Notification(), source, new String[] { "body",
				"\n\t\t\t\t\tself.whose = null or notification.receivers->exists(r| r = self.whose or self.whose.responsiblePersons->includes(r))" });
		addAnnotation(getPolicyStatement__IsBasedOnConsentOrContract__SharedPrivacyData(), source, new String[] {
				"body",
				"\n\t\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t\tlet consentOfSubject : Boolean = not(self.how = null) and not(self.how.consent = null) and\n\t\t\t\t\t\tif(self.whose.type = PrincipalType::NaturalPerson and self.whose.age < privacyPolicy.privacyPolicyHelper.legalAgeLimitFor(self.whose)) then\n\t\t\t\t\t\t\tself.whose.responsiblePersons->exists(person| self.how.consent.providedBy = person)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tself.how.consent.providedBy = self.whose or self.whose.responsiblePersons->exists(person| self.how.consent.providedBy = person)\n\t\t\t\t\t\tendif in\n\t\t\t\t\tconsentOfSubject or self.isContractProvidedBySubject() or\n\t\t\t\t\t(not(self.when = null) and\n\t\t\t\t\tprivacyPolicy.policyStatements->exists(st| not(st.whose = null) and st.whose = self.whose and\n\t\t\t\t\t\tnot(st.what = null) and not(st.when = null) and\n\t\t\t\t\t\tst.what.actions->exists(act| act = Action::Collecting) and st.what.datas->exists(d| d = data) and\n\t\t\t\t\t\tprivacyPolicy.privacyPolicyHelper.areIntervalsOverlap(self.when, st.when) and\n\t\t\t\t\t\t((not(st.how = null) and not(st.how.consent = null)) or st.isContractProvidedBySubject())))" });
		addAnnotation(getPolicyStatement__IsTransferToThirdCountry(), source, new String[] { "body",
				"\n\t\t\t\t\t(not(self.what = null) and self.what.actions->exists(act| act = Action::Transfer) and\n\t\t\t\t\tnot(self.where = null) and not(self.where.destination = null) and\n\t\t\t\t\tnot(PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.isInEEA(self.where.destination)) and\n\t\t\t\t\tnot(not(self.whom = null) and\n\t\t\t\t\t\t((not(self.whose = null) and (self.whom = self.whose or self.whose.responsiblePersons->includes(self.whom))) or\n\t\t\t\t\t\t(self.whom.type = PrincipalType::NaturalPerson and\n\t\t\t\t\t\t\t(let owner : Principal = PrivacyPolicy.allInstances()->asSequence()->first().owner in not(owner = null) and owner.equals(self.whom))))))\n\t\t\t\t\tor self.usesProviderOutsideEEA()" });
		addAnnotation(getPolicyStatement__IsResearchWithSafeguards(), source, new String[] { "body",
				"(self.hasProcessingReason(ProcessingReason::Research) or self.hasProcessingReason(ProcessingReason::StatisticalPurposes)) and\n\t\t\t\tnot(self.what = null) and self.what.datas->forAll(data| data.additionalProtectionControls->notEmpty())" });
		addAnnotation(getPolicyStatement__UsesProviderOutsideEEA(), source, new String[] { "body",
				"not(self.what = null) and self.what.providers->exists(p| not(p.located = null) and\n\t\t\t\tnot(PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.isInEEA(p.located)))" });
		addAnnotation(principalEClass, source, new String[] { "NaturalPersonCannotContainSubPrincipals",
				"\n\t\t\tif(self.type = PrincipalType::NaturalPerson) then\n\t\t\t\tself.subPrincipals->isEmpty()\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif",
				"JuvenileShouldHaveResponsiblePerson",
				"Tuple {\n\tmessage : String = \'Based on Art8 and national law\',\n\tstatus : Boolean = \n\t\tif(self.type = PrincipalType::NaturalPerson and self.age < PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.legalAgeLimitFor(self)) then\n\t\t\t\tnot(self.responsiblePersons->isEmpty())\n\t\t\telse\n\t\t\t\ttrue\n\t\tendif\n}.status" });
		addAnnotation(getPrincipal__Equals__Principal(), source, new String[] { "body",
				"if(self = null) then\n\t\t\t\t\tfalse\n\t\t\t\telse\n\t\t\t\t\tself = observed or self.subPrincipals->closure(subPrincipals)->includes(observed)\n\t\t\t\tendif" });
		addAnnotation(getLocation__Equals__Location(), source, new String[] { "body",
				"self = observed or self.subLocations->closure(subLocations)->includes(observed)" });
		addAnnotation(timeIntervalEClass, source, new String[] { "OnlyAfterOrAfterWithBefore",
				"Tuple {\n\tmessage : String = \'After interval should be defined alone or with before interval\',\n\tstatus : Boolean = \n\t\t\tself.isTypeDefinedWithOtherType(TimePreposition::after, TimePreposition::before)\n}.status",
				"OnlyFromOrFromWithTo",
				"Tuple {\n\tmessage : String = \'From interval should be defined alone or with to interval\',\n\tstatus : Boolean = \n\t\t\tself.isTypeDefinedWithOtherType(TimePreposition::from, TimePreposition::to)\n}.status",
				"AtTypeShouldBeDefinedAlone",
				"Tuple {\n\tmessage : String = \'At statement should be defined alone\',\n\tstatus : Boolean = \n\t\t\tself.isTypeForbidden(TimePreposition::at)\n}.status",
				"UntilTypeShouldBeDefinedAlone",
				"Tuple {\n\tmessage : String = \'Until statement should be defined alone\',\n\tstatus : Boolean = \n\t\t\tself.isTypeForbidden(TimePreposition::until)\n}.status",
				"AfterStatementBeforeBeforeStatement",
				"Tuple {\n\tmessage : String = \'After interval should be defined before before interval\',\n\tstatus : Boolean = \n\t\t\tself.isValid(TimePreposition::after, TimePreposition::before)\n}.status",
				"FromStatementBeforeToStatement",
				"Tuple {\n\tmessage : String = \'From interval should be defined before to interval\',\n\tstatus : Boolean = \n\t\t\tself.isValid(TimePreposition::from, TimePreposition::to)\n}.status" });
		addAnnotation(getTimeInterval__IsTypeDefinedWithOtherType__TimePreposition_TimePreposition(), source,
				new String[] { "body",
						"\n\t\t\t\tif(self.start.preposition = firstPrepositionType) then\n\t\t\t\t\tself.end.preposition = secondPrepositionType\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\t\tendif" });
		addAnnotation(getTimeInterval__IsTypeForbidden__TimePreposition(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.start.preposition = prepositionType or self.end.preposition = prepositionType) then\n\t\t\t\t\t\tfalse\n\t\t\t\t\telse \n\t\t\t\t\t\ttrue\n\t\t\t\t\tendif" });
		addAnnotation(getTimeInterval__IsValid__TimePreposition_TimePreposition(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.start.preposition = firstPrepositionType and self.end.preposition = secondPrepositionType) then\n\t\t\t\t\t\tself.start.dateTime < self.end.dateTime\n\t\t\t\t\telse \n\t\t\t\t\t\tif(self.end.preposition = firstPrepositionType and self.start.preposition = secondPrepositionType) then\n\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(purposeEClass, source, new String[] { "ResearchShouldNotContainThisSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::Research, \n\t\t\t\tSequence{ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other, ProcessingReasonSubtype::Scientific, ProcessingReasonSubtype::Historical,\n\t\t\t\t\tProcessingReasonSubtype::Statistical\n\t\t\t\t})",
				"PublicHealthShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::PublicHealth, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"OutOfScopeShouldNotContainThisSubReason",
				"\n\t\t\tisSubPurposeValid(ProcessingReason::OutOfScope, \n\t\t\t\tSequence{ProcessingReasonSubtype::OutOfEU,\n\t\t\t\t\tProcessingReasonSubtype::PersonalActivity, ProcessingReasonSubtype::SpecialScopeOfActivity, ProcessingReasonSubtype::None,\n\t\t\t\t\tProcessingReasonSubtype::Other\n\t\t\t\t})",
				"PublicInterestShouldNotContainThisSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::PublicInterest, \n\t\t\t\tSequence{ProcessingReasonSubtype::Prevention,ProcessingReasonSubtype::Investigation,ProcessingReasonSubtype::Detection,\n\t\t\t\t\tProcessingReasonSubtype::Prosecution, ProcessingReasonSubtype::PreventionOfThreats,ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other})",
				"StatisticalPurposesShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::StatisticalPurposes, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"ExercisingSpecificRightsPurposesCannotContainThisSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::ExercisingSpecificRights, \n\t\t\t\tSequence{ProcessingReasonSubtype::Employment, ProcessingReasonSubtype::SocialSecurity,ProcessingReasonSubtype::SocialProtection, \n\t\t\t\tProcessingReasonSubtype::None, ProcessingReasonSubtype::Other})",
				"MarketingShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::Marketing, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"TestingShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::Testing, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"ProfilingShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::Profiling, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"ProtectTheVitalInterestsOfTheDataSubjectShouldNotContainThisSubReason",
				"\n\t\t\tisSubPurposeValid(ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject, \n\t\t\t\tSequence{ProcessingReasonSubtype::PhysicallyIncapable,ProcessingReasonSubtype::LegallyIncapable, ProcessingReasonSubtype::Other, ProcessingReasonSubtype::None})",
				"LegitimateInterestsShouldNotContainThisSubReason",
				"\n\t\t\tisSubPurposeValid(ProcessingReason::LegitimateInterests, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"StopProcessingShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::StopProcessing, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"ContractPerformanceCannotContainThisSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::ContractPerformance, \n\t\t\t\tSequence{ProcessingReasonSubtype::PreContractual, \n\t\t\t\tProcessingReasonSubtype::None, ProcessingReasonSubtype::Other})",
				"LegalObligationShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::LegalObligation, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"LegalClaimsShouldNotContainThisSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::LegalClaims, \n\t\t\t\tSequence{ProcessingReasonSubtype::ProtectionOfRightsOfOthers, ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other})",
				"HealthCareShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::HealthCare, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})",
				"NotForProfitBodyActivityShouldNotContainSubReason",
				"\n\t\t\t\tisSubPurposeValid(ProcessingReason::NotForProfitBodyActivity, \n\t\t\t\tSequence{ProcessingReasonSubtype::None})" });
		addAnnotation(getPurpose__IsValid__Purpose(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.processingReason = null) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse if(self.processingReasonSubtype = null) then\n\t\t\t\t\t\t\t(not(purpose.processingReason = null) and self.processingReason = purpose.processingReason) \n\t\t\t\t\t\t\tor\n\t\t\t\t\t\t\t(self.subPurposes->notEmpty() and self.subPurposes->exists(s| s.isValid(purpose)))\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\t(not(purpose.processingReason = null) and not(purpose.processingReasonSubtype = null) \n\t\t\t\t\t\t\tand self.processingReason = purpose.processingReason and self.processingReasonSubtype = purpose.processingReasonSubtype)\n\t\t\t\t\t\t\tor \n\t\t\t\t\t\t\t(self.subPurposes->notEmpty() and self.subPurposes->exists(s| s.isValid(purpose)))\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(getPurpose__IsSubPurposeValid__ProcessingReason_EList(), source, new String[] { "body",
				"if(self.processingReason = null) then\n\t\t\t\t\ttrue\n\t\t\t\t  else \n\t\t\t\t  \tif(self.processingReason = reason) then\n\t\t\t\t  \t\tif(self.processingReasonSubtype = null) then\n\t\t\t\t  \t\t\ttrue\n\t\t\t\t  \t\telse\n\t\t\t\t  \t\t\tsubreasons->exists(r| r = self.processingReasonSubtype)\n\t\t\t\t  \t\tendif\n\t\t\t\t  \telse\n\t\t\t\t  \t\ttrue\n\t\t\t\t  \tendif\n\t\t\t\t  endif" });
		addAnnotation(getPurpose__ContainsAllowedPurposeReasonAndSubreason__ProcessingReason_EList(), source,
				new String[] { "body",
						"self.allPurposes()->exists(p| p.processingReason = allowedReason and allowedSubreasons->includes(p.processingReasonSubtype))" });
		addAnnotation(getPurpose__AllPurposes(), source, new String[] { "body", "self->closure(subPurposes)" });
		addAnnotation(complaintEClass, source, new String[] { "UserDoesNotHavePermissionToWithdrawConsent",
				"Tuple {\n\tmessage : String = \'Based on Art7\',\n\tstatus : Boolean = \n\t\t\tif(not(self.action.oclIsKindOf(Withdraw))) then\n\t\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet withdraw : Withdraw = self.action.oclAsType(Withdraw) in\n\t\t\t\t\tself.who = withdraw.subject.providedBy or withdraw.subject.providedBy.responsiblePersons->exists(rp| rp = self.who) or\n\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().policyStatements->exists(st| not(st.how = null) and st.how.consent = withdraw.subject and\n\t\t\t\t\t\tnot(st.whose = null) and (st.whose = self.who or st.whose.responsiblePersons->exists(rp| rp = self.who)))\n\t\t\tendif\n}.status",
				"ConsentWithdrawalShouldBeExecutedAsSoonAsPossible",
				"Tuple {\n\tmessage : String = \'Based on Art7\',\n\tstatus : Boolean = \n\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tif(not(self.action.oclIsKindOf(Withdraw))) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\tlet withdraw : Withdraw = self.action.oclAsType(Withdraw) in\n\t\t\t\tprivacyPolicy.policyStatements->exists(stmt| not(stmt.what = null) and stmt.what.actions->exists(action| action = Action::StopProcessing) and \n\t\t\t\t\t\t\tnot(stmt.whose = null) and privacyPolicy.policyStatements->exists(st| not(st.how = null) and st.how.consent = withdraw.subject and st.whose = stmt.whose) and\n\t\t\t\t\t\t\tnot(stmt.when = null) and not(privacyPolicy.privacyPolicyHelper.isDateAfterInterval(stmt.when, self.when)) \n\t\t\t\t\t\t\tand not(stmt.causedBy = null) and stmt.causedBy = self)\n\t\t\t  endif\n}.status",
				"SubjectShouldBeNotifiedAboutExistingComplaintForRectification",
				"Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(self.action.oclIsKindOf(ComplaintBasedOnData)) then\n\t\t\t\tlet basedOnData : ComplaintBasedOnData = self.action.oclAsType(ComplaintBasedOnData) in\n\t\t\t\t\tif(basedOnData.type = ComplaintBasedOnDataType::Rectification)then\n\t\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\t\t\tnotification.type = NotificationType::Rectification and notification.receivers->includes(self.who)\n\t\t\t\t\t\t)\n\t\t\t\t\telse\n\t\t\t\t\t\ttrue\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"SubjectShouldBeNotifiedAboutExistingComplaintForErasure",
				"Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(self.action.oclIsKindOf(ComplaintBasedOnData)) then\n\t\t\t\tlet basedOnData : ComplaintBasedOnData = self.action.oclAsType(ComplaintBasedOnData) in\n\t\t\t\t\tif(basedOnData.type = ComplaintBasedOnDataType::Erasure)then\n\t\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\t\t\tnotification.type = NotificationType::Erasure and notification.receivers->includes(self.who)\n\t\t\t\t\t\t)\n\t\t\t\t\telse\n\t\t\t\t\t\ttrue\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"CannotIdentifyDataFromComplaint",
				"Tuple {\n\tmessage : String = \'Based on Art11\',\n\tstatus : Boolean = \n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnData))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet basedOnData : ComplaintBasedOnData = self.action.oclAsType(ComplaintBasedOnData) in\n\t\t\t\t\tnot(basedOnData.denialReason = null) or\n\t\t\t\t\tbasedOnData.subject->forAll(data: PrivacyData|\n\t\t\t\t\tprivacyPolicy.policyStatements->exists(stmt| not(stmt.what = null) and stmt.what.actions->exists(action| action = Action::Collecting) and \n\t\t\t\t\t\tnot(stmt.whose = null) and (stmt.whose = self.who or stmt.whose.responsiblePersons->exists(rp| rp = self.who))\n\t\t\t\t\t\tand (stmt.when = null or\n\t\t\t\t\t\t\t(stmt.when.oclIsKindOf(TimeStatement) and (stmt.when.oclAsType(TimeStatement).preposition = TimePreposition::until or\n\t\t\t\t\t\t\t\tstmt.when.oclAsType(TimeStatement).preposition = TimePreposition::before)) or\n\t\t\t\t\t\t\tnot(privacyPolicy.privacyPolicyHelper.isDateBeforeInterval(stmt.when, self.when)))\n\t\t\t\t\t\tand stmt.what.datas->exists(selectedData| selectedData.privacydata = data)\n\t\t\t\t\t)\n\t\t\t\t)\n\t\t  endif\n}.status",
				"RectificationShouldBeExecutedAsSoonAsPossible",
				"Tuple {\n\tmessage : String = \'Based on Art16\',\n\tstatus : Boolean = \n\t\t\tdoesPolicyStatementExists(Action::Rectification,ComplaintBasedOnDataType::Rectification)\n}.status",
				"ErasureShouldBeExecutedAsSoonAsPossible",
				"Tuple {\n\tmessage : String = \'Based on Art17\',\n\tstatus : Boolean = \n\t\t\tdoesPolicyStatementExists(Action::Erasure,ComplaintBasedOnDataType::Erasure)\n}.status",
				"InvalidTypeOfPurposeForAnObject",
				"Tuple {\n\tmessage : String = \'Based on Art21\',\n\tstatus : Boolean = \n\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnAction))) then\n\t\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet basedOnAction : ComplaintBasedOnAction = self.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\tif(basedOnAction.statement = null or basedOnAction.statement.why = null or not(basedOnAction.denialReason = null) or basedOnAction.type = ComplaintBasedOnActionType::Restriction) then\n\t\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::Marketing, Sequence{ProcessingReasonSubtype::None})\n\t\t\t\t\tor\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::Profiling, Sequence{ProcessingReasonSubtype::None})\n\t\t\t\t\tor\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::LegitimateInterests, Sequence{ProcessingReasonSubtype::None})\n\t\t\t\t\tor\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::PublicInterest, Sequence{ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other})\n\t\t\t\t\tor\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::Research, Sequence{ProcessingReasonSubtype::None, ProcessingReasonSubtype::Other,\n\t\t\t\t\t\tProcessingReasonSubtype::Scientific, ProcessingReasonSubtype::Historical, ProcessingReasonSubtype::Statistical})\n\t\t\t\t\tor\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::StatisticalPurposes, Sequence{ProcessingReasonSubtype::None})\n\t\t\t\tendif\n\t\t\tendif\n}.status",
				"UserDoesNotHavePermissionToComplain",
				"Tuple {\n\tmessage : String = \'Based on Art18 and Art21\',\n\tstatus : Boolean = \n\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnAction))) then\n\t\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet basedOnAction : ComplaintBasedOnAction = self.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\t\tnot(basedOnAction.statement = null) and not(basedOnAction.statement.whose = null) \n\t\t\t\t\tand \n\t\t\t\t\t(basedOnAction.statement.whose = self.who or basedOnAction.statement.whose.responsiblePersons->exists(rp| rp = self.who))\n\t\t\tendif\n}.status",
				"StopProcessingShouldBeExecutedAsSoonAsPossible",
				"Tuple {\n\tmessage : String = \'Based on Art21\',\n\tstatus : Boolean = \n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnAction))) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\tlet basedOnAction : ComplaintBasedOnAction = self.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\tlet directMarketing : Boolean = not(basedOnAction.statement = null) and not(basedOnAction.statement.why = null) and\n\t\t\t\t\tbasedOnAction.statement.why.containsAllowedPurposeReasonAndSubreason(ProcessingReason::Marketing, Sequence{ProcessingReasonSubtype::None}) in\n\t\t\t\t\tif(((not(basedOnAction.denialReason = null) or basedOnAction.status = ComplaintStatus::Denied) and not(directMarketing)) or\n\t\t\t\t\tbasedOnAction.type = ComplaintBasedOnActionType::Restriction) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tprivacyPolicy.policyStatements->exists(stmt| not(stmt.what = null) and stmt.what.actions->exists(action| action = Action::StopProcessing) and \n\t\t\t\t\t\t\tnot(stmt.causedBy = null) and stmt.causedBy = self and\n\t\t\t\t\t\t(stmt.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(stmt.when, self.when))))\n\t\t\t\t\tendif\n\t\t\t  endif\n}.status",
				"RestrictionShouldBeExecutedAsSoonAsPossible",
				"Tuple {\n\tmessage : String = \'Based on Art18\',\n\tstatus : Boolean = \n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnAction))) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\tlet basedOnAction : ComplaintBasedOnAction = self.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\t\tif(not(basedOnAction.type = ComplaintBasedOnActionType::Restriction) or not(basedOnAction.denialReason = null) or\n\t\t\t\t\tbasedOnAction.status = ComplaintStatus::Denied) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\t\tprivacyPolicy.policyStatements->exists(stmt| not(stmt.what = null) and stmt.what.actions->exists(action| action = Action::RestrictProcessing) and \n\t\t\t\t\t\t\tnot(stmt.causedBy = null) and stmt.causedBy = self and\n\t\t\t\t\t\t(stmt.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(stmt.when, self.when))))\n\t\t\t\t\tendif\n\t\t\t  endif\n}.status",
				"RecipientsShouldBeNotifiedAboutRestriction",
				"Tuple {\n\tmessage : String = \'Based on Art19\',\n\tstatus : Boolean = \n\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnAction))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\tlet basedOnAction : ComplaintBasedOnAction = self.action.oclAsType(ComplaintBasedOnAction) in\n\t\t\t\tif(not(basedOnAction.type = ComplaintBasedOnActionType::Restriction) or not(basedOnAction.denialReason = null)) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\t\tprivacyPolicy.notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\t\tnotification.type = NotificationType::Restriction) and\n\t\t\t\t\t(basedOnAction.statement = null or basedOnAction.statement.whose = null or basedOnAction.statement.what = null or\n\t\t\t\t\tprivacyPolicy.policyStatements->select(tr| not(tr.what = null) and\n\t\t\t\t\t\ttr.what.actions->exists(act| act = Action::Transfer) and\n\t\t\t\t\t\tnot(tr.whose = null) and tr.whose = basedOnAction.statement.whose and not(tr.whom = null) and\n\t\t\t\t\t\ttr.what.datas->exists(d| basedOnAction.statement.what.datas->exists(sd| sd.privacydata = d.privacydata)) and\n\t\t\t\t\t\t(tr.when = null or self.when = null or not(privacyPolicy.privacyPolicyHelper.isDateBeforeInterval(tr.when, self.when))))\n\t\t\t\t\t->forAll(tr| privacyPolicy.notifications->exists(notification| notification.causedBy = self and\n\t\t\t\t\t\tnotification.type = NotificationType::Restriction and notification.receivers->includes(tr.whom))))\n\t\t\t\tendif\n\t\t\tendif\n}.status",
				"RequestShouldBeHandledWithinDeadline",
				"Tuple {\n\tmessage : String = \'Based on Art12\',\n\tstatus : Boolean = \n\t\t\tif(self.responseDeadline = null or self.action.oclIsKindOf(Withdraw)) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tlet executions : Sequence(PolicyStatement) = privacyPolicy.policyStatements->select(st| not(st.causedBy = null) and st.causedBy = self and\n\t\t\t\t\tnot(st.what = null) and not(st.what.actions->exists(act| act = Action::LiftRestriction)))->asSequence() in\n\t\t\t\tnot(self.responseDeadline < self.when)\n\t\t\t\tand\n\t\t\t\texecutions->forAll(st| st.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeEndAfterDate(st.when, self.responseDeadline)))\n\t\t\t\tand\n\t\t\t\tprivacyPolicy.notifications->select(n| (n.causedBy = self or executions->includes(n.causedBy)) and n.receivers->includes(self.who) and\n\t\t\t\t\tnot(n.type = NotificationType::RestrictionLifted))->forAll(n| not(n.when > self.responseDeadline))\n\t\t\t\tand\n\t\t\t\t(not(self.action.oclIsKindOf(AbstractComplaint)) or self.action.oclAsType(AbstractComplaint).denialReason = null or\n\t\t\t\t\tnot(self.action.oclAsType(AbstractComplaint).denialReason.when > self.responseDeadline))\n\t\t\tendif\n}.status",
				"DataShouldBeErasedAfterConsentWithdrawal",
				"Tuple {\n\tmessage : String = \'Based on Art17\',\n\tstatus : Boolean = \n\t\t\tif(not(self.action.oclIsKindOf(Withdraw))) then\n\t\t\t\ttrue\n\t\t\telse\n\t\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tlet withdraw : Withdraw = self.action.oclAsType(Withdraw) in\n\t\t\t\tlet retentionReasons = Sequence{ProcessingReason::PublicInterest, ProcessingReason::LegitimateInterests, ProcessingReason::ProtectTheVitalInterestsOfTheDataSubject,\n\t\t\t\t\tProcessingReason::LegalObligation, ProcessingReason::ContractPerformance, ProcessingReason::LegalClaims, ProcessingReason::PublicHealth,\n\t\t\t\t\tProcessingReason::Research, ProcessingReason::StatisticalPurposes} in\n\t\t\t\tprivacyPolicy.policyStatements->select(st| not(st.how = null) and st.how.consent = withdraw.subject and not(st.whose = null) and\n\t\t\t\t\tnot(st.what = null) and st.what.actions->exists(act| act = Action::Collecting))\n\t\t\t\t->forAll(st| st.what.datas->forAll(data|\n\t\t\t\t\tprivacyPolicy.policyStatements->exists(er| not(er.what = null) and er.what.actions->exists(act| act = Action::Erasure) and\n\t\t\t\t\t\tnot(er.whose = null) and er.whose = st.whose and er.what.datas->exists(d| d = data))\n\t\t\t\t\tor\n\t\t\t\t\tprivacyPolicy.policyStatements->exists(other| not(other = st) and not(other.whose = null) and other.whose = st.whose and\n\t\t\t\t\t\tnot(other.what = null) and other.what.datas->exists(d| d = data) and\n\t\t\t\t\t\tother.what.actions->exists(act| act = Action::Collecting or act = Action::Store) and\n\t\t\t\t\t\t((not(other.how = null) and not(other.how.consent = null) and not(other.how.consent = withdraw.subject) and\n\t\t\t\t\t\t\tother.what.actions->exists(act| act = Action::Collecting)) or\n\t\t\t\t\t\t(not(other.why = null) and other.why.allPurposes()->exists(p| retentionReasons->includes(p.processingReason)) and\n\t\t\t\t\t\t\t(st.when = null or (not(other.when = null) and privacyPolicy.privacyPolicyHelper.areIntervalsOverlap(st.when, other.when))))))\n\t\t\t\t))\n\t\t\tendif\n}.status" });
		addAnnotation(getComplaint__DoesPolicyStatementExists__Action_ComplaintBasedOnDataType(), source, new String[] {
				"body",
				"\t\t \t\n\t\t\tlet privacyPolicy : PrivacyPolicy = PrivacyPolicy.allInstances()->asSequence()->first() in\n\t\t\t\tif(not(self.action.oclIsKindOf(ComplaintBasedOnData))) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\tlet basedOnData : ComplaintBasedOnData = self.action.oclAsType(ComplaintBasedOnData) in\n\t\t\t\tif(basedOnData.type = type) then\n\t\t\t\t\tif(not(basedOnData.denialReason = null) or basedOnData.status = ComplaintStatus::Denied) then\n\t\t\t\t\t\ttrue\n\t\t\t\t\telse\n\t\t\t\t\tbasedOnData.subject->forAll(data: PrivacyData|\n\t\t\t\t\t\tprivacyPolicy.policyStatements->exists(stmt| not(stmt.what = null) and stmt.what.actions->exists(action| action = actionType) and \n\t\t\t\t\t\t\tnot(stmt.whose = null) and (stmt.whose = self.who or stmt.whose.responsiblePersons->exists(rp| rp = self.who)) and (stmt.when = null or not(privacyPolicy.privacyPolicyHelper.doesTimeStartBeforeDate(stmt.when, self.when))) \n\t\t\t\t\t\t\tand stmt.what.datas->exists(selectedData| selectedData.privacydata = data) and not(stmt.causedBy = null) and stmt.causedBy = self)\n\t\t\t\t\t)\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\ttrue\n\t\t\t\tendif\n\t\t\t  endif" });
		addAnnotation(getPrivacyPolicyHelper__IsPolicyControlValid__String(), source, new String[] { "body",
				"PrivacyPolicy.allInstances()->asSequence()->first().configurationManager.protectionControlMethods->exists(q | q = policyControl)" });
		addAnnotation(getPrivacyPolicyHelper__IsDataSourceValid__String(), source, new String[] { "body",
				"PrivacyPolicy.allInstances()->asSequence()->first().configurationManager.dataSources->exists(q | q = dataSource)" });
		addAnnotation(getPrivacyPolicyHelper__AreIntervalsOverlap__AbstractTime_AbstractTime(), source, new String[] {
				"body",
				"if(time2.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\tlet timestmt : TimeStatement = time2.oclAsType(TimeStatement) in \n\t\t\t\t\tif(timestmt.preposition = TimePreposition::until) then\n\t\t\t\t\t\tnot(isDateBeforeInterval(time1, timestmt.dateTime))\n\t\t\t\t\telse\n\t\t\t\t\t\tareDatesOverlap(time1, timestmt.dateTime)\n\t\t\t\t\tendif\n\t\t\t\t  else\n\t\t\t\t\tlet interval : TimeInterval = time2.oclAsType(TimeInterval) in\n\t\t\t  \t\tif(interval.start.preposition = TimePreposition::from or interval.start.preposition = TimePreposition::after or interval.start.preposition = TimePreposition::at) then\n\t\t\t\t\t\tareDatesOverlap(time1, interval.start.dateTime) and\n\t\t\t\t\t\tif(interval.end.preposition = TimePreposition::before) then\n\t\t\t\t\t\t\tnot(areDatesOverlap(time1, interval.end.dateTime))\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tnot(isDateBeforeInterval(time1, interval.end.dateTime))\n\t\t\t\t\t\tendif\n\t\t\t\t\telse\n\t\t\t\t\t\tnot(areDatesOverlap(time1, interval.start.dateTime)) and areDatesOverlap(time1, interval.end.dateTime)\n\t\t\t\t\tendif\n\t\t\t\t  endif" });
		addAnnotation(getPrivacyPolicyHelper__AreDatesOverlap__AbstractTime_Date(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\tlet timestmt : TimeStatement = time.oclAsType(TimeStatement) in \n\t\t\t\t\tnot(timestmt.dateTime < date)\n\t\t\t\telse\n\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in\n\t\t\t\t\tif(interval.start.preposition = TimePreposition::from or interval.start.preposition = TimePreposition::after) then\n\t\t\t\t\t\tnot(interval.start.dateTime < date) and (not(interval.end.dateTime < date))\n\t\t\t\t\telse \n\t\t\t\t\t\tnot(interval.start.dateTime > date) and (not(interval.end.dateTime > date))\n\t\t\t\t\tendif\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__DoesIntervalStartBeforeInterval__AbstractTime_AbstractTime(), source,
				new String[] { "body",
						"if(startInterval.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\tlet timestmt : TimeStatement = startInterval.oclAsType(TimeStatement) in \n\t\t\t\t\tisDateBeforeInterval(finishInterval, timestmt.dateTime)\n\t\t\t\t  else\n\t\t\t\t\tlet interval : TimeInterval = startInterval.oclAsType(TimeInterval) in\n\t\t\t  \t\tif(interval.start.preposition = TimePreposition::from or interval.start.preposition = TimePreposition::after or interval.start.preposition = TimePreposition::at) then\n\t\t\t\t\t\tisDateBeforeInterval(finishInterval, interval.start.dateTime) and not(isDateBeforeInterval(finishInterval, interval.end.dateTime))\n\t\t\t\t\telse\n\t\t\t\t\t\tnot(isDateBeforeInterval(finishInterval, interval.start.dateTime)) and isDateBeforeInterval(finishInterval, interval.end.dateTime)\n\t\t\t\t\tendif\n\t\t\t\t  endif" });
		addAnnotation(getPrivacyPolicyHelper__IsDateBeforeInterval__AbstractTime_Date(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\tlet timestmt : TimeStatement = time.oclAsType(TimeStatement) in \n\t\t\t\t\t(date < timestmt.dateTime)\n\t\t\t\telse\n\t\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in\n\t\t\t\t\tif(interval.start.preposition = TimePreposition::from or interval.start.preposition = TimePreposition::after) then\n\t\t\t\t\t\tif(interval.start.dateTime < interval.end.dateTime) then\n\t\t\t\t\t\t\tinterval.start.dateTime > date and interval.end.dateTime > date\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\tendif\n\t\t\t\t\telse \n\t\t\t\t\t\tif(interval.end.dateTime < interval.start.dateTime) then\n\t\t\t\t\t\t\tinterval.start.dateTime > date and interval.end.dateTime > date\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__IsDateAfterInterval__AbstractTime_Date(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\tlet timestmt : TimeStatement = time.oclAsType(TimeStatement) in \n\t\t\t\t\t(timestmt.dateTime < date)\n\t\t\t\telse\n\t\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in\n\t\t\t\t\tif(interval.start.preposition = TimePreposition::from or interval.start.preposition = TimePreposition::after) then\n\t\t\t\t\t\tif(interval.start.dateTime < interval.end.dateTime) then\n\t\t\t\t\t\t\tinterval.start.dateTime < date and interval.end.dateTime < date\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\tendif\n\t\t\t\t\telse \n\t\t\t\t\t\tif(interval.end.dateTime < interval.start.dateTime) then\n\t\t\t\t\t\t\tinterval.start.dateTime < date and interval.end.dateTime < date\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__DoesTimeEndAfterDate__AbstractTime_Date(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\tlet timestmt : TimeStatement = time.oclAsType(TimeStatement) in\n\t\t\t\t\ttimestmt.dateTime > date\n\t\t\t\telse\n\t\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in\n\t\t\t\t\tinterval.start.dateTime > date or interval.end.dateTime > date\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__DoesTimeStartBeforeDate__AbstractTime_Date(), source, new String[] {
				"body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\tlet timestmt : TimeStatement = time.oclAsType(TimeStatement) in\n\t\t\t\t\ttimestmt.dateTime < date\n\t\t\t\telse\n\t\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in\n\t\t\t\t\tinterval.start.dateTime < date or interval.end.dateTime < date\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__HasDefinedEnd__AbstractTime(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeInterval)) then\n\t\t\t\t\ttrue\n\t\t\t\telse\n\t\t\t\t\ttime.oclAsType(TimeStatement).preposition = TimePreposition::until\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__EndOfTime__AbstractTime(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\ttime.oclAsType(TimeStatement).dateTime\n\t\t\t\telse\n\t\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in\n\t\t\t\t\tif(interval.end.dateTime < interval.start.dateTime) then\n\t\t\t\t\t\tinterval.start.dateTime\n\t\t\t\t\telse\n\t\t\t\t\t\tinterval.end.dateTime\n\t\t\t\t\tendif\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__IsDateInInterval__AbstractTime_Date(), source, new String[] { "body",
				"\n\t\t\t\tif(time.oclIsKindOf(TimeStatement)) then\n\t\t\t\t\tlet timestmt : TimeStatement = time.oclAsType(TimeStatement) in \n\t\t\t\t\tif(timestmt.preposition = TimePreposition::at) then\n\t\t\t\t\t\ttimestmt.dateTime = date\n\t\t\t\t\telse if(timestmt.preposition = TimePreposition::from or timestmt.preposition = TimePreposition::after) then\n\t\t\t\t\t\tnot(date < timestmt.dateTime)\n\t\t\t\t\telse\n\t\t\t\t\t\tnot(timestmt.dateTime < date)\n\t\t\t\t\tendif\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\tlet interval : TimeInterval = time.oclAsType(TimeInterval) in \n\t\t\t\t\tif(interval.start.preposition = TimePreposition::from or interval.start.preposition = TimePreposition::after) then\n\t\t\t\t\t\tif(interval.start.dateTime < interval.end.dateTime) then\n\t\t\t\t\t\t\tnot(date < interval.start.dateTime) and not(date > interval.end.dateTime)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tnot(date < interval.end.dateTime) and not(date > interval.start.dateTime)\n\t\t\t\t\t\tendif\n\t\t\t\t\telse \n\t\t\t\t\t\tif(interval.end.dateTime < interval.start.dateTime) then\n\t\t\t\t\t\t\tnot(date < interval.end.dateTime) and not(date > interval.start.dateTime)\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tnot(date < interval.start.dateTime) and not(date > interval.end.dateTime)\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__LegalAgeLimitFor__Principal(), source, new String[] { "body",
				"\n\t\t\t\tlet location : Location = if(principal.inhabits = null) then\n\t\t\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().owner.inhabits\n\t\t\t\t\telse\n\t\t\t\t\t\tprincipal.inhabits\n\t\t\t\t\tendif in\n\t\t\t\tif(location.type = LocationType::Country) then\n\t\t\t\t\tlocation.legalAgeLimit\n\t\t\t\telse\n\t\t\t\t\tlet countries : Sequence(Location) = Location.allInstances()->select(l| l.type = LocationType::Country and\n\t\t\t\t\t\tl.subLocations->closure(subLocations)->includes(location))->asSequence() in\n\t\t\t\t\tif(countries->isEmpty()) then\n\t\t\t\t\t\tlocation.legalAgeLimit\n\t\t\t\t\telse\n\t\t\t\t\t\tcountries->first().legalAgeLimit\n\t\t\t\t\tendif\n\t\t\t\tendif" });
		addAnnotation(getPrivacyPolicyHelper__IsInEEA__Location(), source, new String[] { "body",
				"\n\t\t\t\t\tif(location.type = LocationType::Country) then\n\t\t\t\t\t\tlocation.isEUMember\n\t\t\t\t\telse\n\t\t\t\t\t\tlet countries : Sequence(Location) = Location.allInstances()->select(l| l.type = LocationType::Country and\n\t\t\t\t\t\t\tl.subLocations->closure(subLocations)->includes(location))->asSequence() in\n\t\t\t\t\t\tif(countries->isEmpty()) then location.isEUMember else countries->first().isEUMember endif\n\t\t\t\t\tendif" });
		addAnnotation(getWhere__Equals__Where(), source, new String[] { "body",
				"\n\t\t\t\t\tif(self.source = null) then\n\t\t\t\t\t\tif(self.destination = null) then\n\t\t\t\t\t\t\ttrue\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tif(observed.destination = null) then\n\t\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\t\telse\n\t\t\t\t\t\t\t\tself.destination.equals(observed.destination)\n\t\t\t\t\t\t\tendif\n\t\t\t\t\t\tendif\n\t\t\t\t\t\n\t\t\t\t\telse\n\t\t\t\t\t\tif(self.destination = null) then\n\t\t\t\t\t\t\tif(observed.source = null) then\n\t\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\t\telse\n\t\t\t\t\t\t\t\tself.source.equals(observed.source)\n\t\t\t\t\t\t\tendif\n\t\t\t\t\t\telse\n\t\t\t\t\t\t\tif(observed.destination = null) then\n\t\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\t\telse\n\t\t\t\t\t\t\t\tif(observed.source = null) then\n\t\t\t\t\t\t\t\tfalse\n\t\t\t\t\t\t\telse\n\t\t\t\t\t\t\t\tself.source.equals(observed.source) and self.destination.equals(observed.destination)\n\t\t\t\t\t\t\tendif\n\t\t\t\t\t\t\tendif\n\t\t\t\t\t\tendif\n\t\t\t\t\tendif" });
		addAnnotation(abstractPaperEClass, source, new String[] { "StartDateShouldBeBeforeTerminationDate",
				"Tuple {\n\tmessage : String = \'Termination date is before start date\',\n\tstatus : Boolean = \n\t\t\tself.terminationDate = null or (not(self.startDate > self.terminationDate))\n}.status",
				"PaperShouldHaveParty",
				"Tuple {\n\tmessage : String = \'A consent or a document must be provided by a principal, and a contract must have a principal or a provider as a party\',\n\tstatus : Boolean = \n\t\t\tif(self.oclIsKindOf(Contract)) then\n\t\t\t\tnot(self.providedBy = null) or not(self.oclAsType(Contract).provider = null)\n\t\t\telse\n\t\t\t\tnot(self.providedBy = null)\n\t\t\tendif\n}.status" });
		addAnnotation(sharedPrivacyDataEClass, source, new String[] {
				"AdditionalProtectionControlShouldExistInConfiguration",
				"Tuple {\n\tmessage : String = \'Additional protection controls should be defined in configuration.\',\n\tstatus : Boolean = \n\t\t\tself.additionalProtectionControls->forAll(protectionControl:String|\n\t\t\t\tPrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.isPolicyControlValid(protectionControl)\n\t\t\t)\n}.status",
				"DataSourceShouldExistInConfiguration",
				"Tuple {\n\tmessage : String = \'Data source should be defined in configuration.\',\n\tstatus : Boolean = \n\t\t\tself.dataSource = null or PrivacyPolicy.allInstances()->asSequence()->first().privacyPolicyHelper.isDataSourceValid(self.dataSource)\n}.status" });
		addAnnotation(notificationEClass, source, new String[] { "ShouldDefineCausedByAsWithdraw",
				"Tuple {\n\tmessage : String = \'NotifyAboutWithdraw should contain causedBy with complaint Withdraw\',\n\tstatus : Boolean = \n\t\t\tif(type = NotificationType::Withdraw) then\n\t\t\t\tif(causedBy.oclIsKindOf(Complaint)) then\n\t\t\t\t\tlet complaint : Complaint = causedBy.oclAsType(Complaint) in\n\t\t\t\t\tcomplaint.action.oclIsKindOf(Withdraw)\n\t\t\t\telse\n\t\t\t\t\tfalse\n\t\t\t\tendif\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"ShouldDefineCausedByAsErasure",
				"Tuple {\n\tmessage : String = \'NotifyAboutErasure should contain causedBy with complaint Erasure\',\n\tstatus : Boolean = \n\t\t\tif(type = NotificationType::Erasure) then\n\t\t\t\tif(causedBy.oclIsKindOf(Complaint)) then\n\t\t\t\t\tlet complaint : Complaint = causedBy.oclAsType(Complaint) in\n\t\t\t\t\tif(complaint.action.oclIsKindOf(ComplaintBasedOnData)) then\n\t\t\t\t\t\tlet basedOnData : ComplaintBasedOnData = complaint.action.oclAsType(ComplaintBasedOnData) in\n\t\t\t\t\t\tbasedOnData.type = ComplaintBasedOnDataType::Erasure\n\t\t\t\t\telse\n\t\t\t\t\t\tfalse\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\tfalse\n\t\t\t\tendif\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"ShouldDefineCausedByAsRectification",
				"Tuple {\n\tmessage : String = \'NotifyAboutRectification should contain causedBy with complaint Rectification\',\n\tstatus : Boolean = \n\t\t\tif(type = NotificationType::Rectification) then\n\t\t\t\tif(causedBy.oclIsKindOf(Complaint)) then\n\t\t\t\t\tlet complaint : Complaint = causedBy.oclAsType(Complaint) in\n\t\t\t\t\tif(complaint.action.oclIsKindOf(ComplaintBasedOnData)) then\n\t\t\t\t\t\tlet basedOnData : ComplaintBasedOnData = complaint.action.oclAsType(ComplaintBasedOnData) in\n\t\t\t\t\t\tbasedOnData.type = ComplaintBasedOnDataType::Rectification\n\t\t\t\t\telse\n\t\t\t\t\t\tfalse\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\tfalse\n\t\t\t\tendif\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"ShouldDefineCausedByAsPrivacyPolicy",
				"Tuple {\n\tmessage : String = \'NotifyAboutCollecting or StopProcessing should contain causedBy with policy statement\',\n\tstatus : Boolean = \n\t\t\tif(type = NotificationType::DataCollecting or type = NotificationType::StopProcessing \n\t\t\t\tor type = NotificationType::ExecutedRectification or type = NotificationType::ExecutedErasure\n\t\t\t\tor type = NotificationType::RestrictionLifted\n\t\t\t) then\n\t\t\t\tcausedBy.oclIsKindOf(PolicyStatement)\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n}.status",
				"ShouldDefineCausedByAsRestriction",
				"Tuple {\n\tmessage : String = \'NotifyAboutRestriction should contain causedBy with complaint Restriction\',\n\tstatus : Boolean = \n\t\t\tif(type = NotificationType::Restriction) then\n\t\t\t\tif(causedBy.oclIsKindOf(Complaint)) then\n\t\t\t\t\tlet complaint : Complaint = causedBy.oclAsType(Complaint) in\n\t\t\t\t\tif(complaint.action.oclIsKindOf(ComplaintBasedOnAction)) then\n\t\t\t\t\t\tcomplaint.action.oclAsType(ComplaintBasedOnAction).type = ComplaintBasedOnActionType::Restriction\n\t\t\t\t\telse\n\t\t\t\t\t\tfalse\n\t\t\t\t\tendif\n\t\t\t\telse\n\t\t\t\t\tfalse\n\t\t\t\tendif\n\t\t\telse\n\t\t\t\ttrue\n\t\t\tendif\n}.status" });
	}

	/**
	 * Initializes the annotations for <b>http:///org/eclipse/emf/ecore/util/ExtendedMetaData</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createExtendedMetaDataAnnotations() {
		String source = "http:///org/eclipse/emf/ecore/util/ExtendedMetaData";
		addAnnotation(getPolicyStatement_When(), source, new String[] { "name", "when" });
	}

} //PrivacyModelPackageImpl
