package com.mobin.mobil.leaderparebrise.DataBase;

import java.util.ArrayList;
import java.util.List;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mobin.mobil.leaderparebrise.model.beanJobs;

public class DatabaseHandler extends SQLiteOpenHelper {

	// All Static variables
	// Database Version
	private static final int DATABASE_VERSION = 7;

	// Database Name
	private static final String DATABASE_NAME = "leaderparebrise";

	// Contacts table name
	private static final String TABLE_EVENTS = "Events";
	private static final String TABLE_STEP3_SESSION = "Session";

	// Contacts Table Columns names
	private static final String KEY_ID = "row_id";
	private static final String KEY_EVENT_ID= "id";
	private static final String KEY_USER_ID = "user_id";
	private static final String KEY_TYPE = "type";
	private static final String KEY_MESSAGE = "message";
	private static final String KEY_LOG_TYPE = "log_type";
	private static final String KEY_START_DATE = "start_date";
	private static final String KEY_END_DATE = "end_date";
	private static final String KEY_EVENT_TYPE = "event_type";
	private static final String KEY_TECHNICIAN_ID = "technician_id";
	private static final String KEY_CURRENT_STEPS = "current_steps";
	private static final String KEY_IS_OTHER_EVENT_WORK = "is_other_event_work";
	private static final String KEY_TECHNICIAN_WORK= "is_technician_work";
	private static final String KEY_VITRAGE_NAME = "vitrage_name";
	private static final String KEY_EXTRA_SCHEDULE_TITLE = "schedule_title";
	private static final String KEY_EXTRA_LATITUDE = "lat";
	private static final String KEY_EXTRA_LONGITUDE = "lng";
	private static final String KEY_EXTRA_DOSSIER_ID = "dossier_id";
	private static final String KEY_EXTRA_ADDRESS_INTERVENTION = "adresse_intervention";
	private static final String KEY_CONTACT_FIRSTNAME = "first_name";
	private static final String KEY_CONTACT_LASTNAME = "last_name";
	private static final String KEY_CONTACT_COMPANY = "company";
	private static final String KEY_CONTACT_EMAIL = "email";
	private static final String KEY_CONTACT_PHONE = "phone";
	private static final String KEY_CONTACT_STREET1 = "street_1";
	private static final String KEY_CONTACT_CITY = "city";
	private static final String KEY_CONTACT_STATE = "state";
	private static final String KEY_CONTACT_COUNTRY = "country";
	private static final String KEY_EXTRA_DATA_IMMATRICULATION = "immatriculation";
	private static final String KEY_EXTRA_DATA_MARQUE = "marque";
	private static final String KEY_EXTRA_DATA_MODEL = "modele";
	private static final String KEY_EXTRA_VERIFICATION_ID = "id_intervention";
	private static final String KEY_EXTRA_VERIFICATION_GREEN_CARD = "green_card";
	private static final String KEY_EXTRA_VERIFICATION_GRAY_CARD = "gray_card";
	private static final String KEY_EXTRA_VERIFICATION_DOCUMENT = "another_document";
	private static final String KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE = "another_document_value";
	private static final String KEY_EXTRA_VERIFICATION_CHECK = "get_check";
	private static final String KEY_EXTRA_VERIFICATION_CHECK_VALUE = "get_check_value";
	private static final String KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION = "check_desc";
	private static final String KEY_EXTRA_VERIFICATION_INSU_NUMBER = "insurance_number";
	private static final String KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE = "insurance_number_value";
	private static final String KEY_AS_BEFORE_DOC_LIST_PDF_NAME = "pdf_name";
	private static final String KEY_AS_BEFORE_DOC_LIST_PDF_URL = "pdf_url";
	private static final String KEY_IS_UPDATABLE = "is_updatable";
	private static final String KEY_STEPS1 = "step1";
	private static final String KEY_STEPS2 = "step2";
	private static final String KEY_STEPS3 = "step3";
	private static final String KEY_STEPS4 = "step4";
	private static final String KEY_STEPS5 = "step5";
	private static final String KEY_KM = "km";
	private static final String KEY_MONTH= "month";
	private static final String KEY_YEAR= "year";
	private static final String KEY_COMMENT= "comment";
	private static final String KEY_DMAGE_IMAGE= "damge_image";
	private static final String KEY_DMAGE_IMAGE_arr= "damge_image_arr";
	private static final String KEY_IS_RAS= "is_ras";
	private static final String KEY_DATE_REQUIRD= "is_date_requird";
	private static final String KEY_SIGNATURE_IMAGE= "signature_image";
	private static final String KEY_DOC1_IMAGE= "doc_image1";
	private static final String KEY_DOC2_IMAGE= "doc_image2";
	private static final String KEY_DOC3_IMAGE= "doc_image3";
	private static final String KEY_DOC4_IMAGE= "doc_image4";
	private static final String KEY_SAEVAY_DATE= "survey_date";
	private static final String KEY_FILTER_BY_DATE= "filter_by_date";
	private static final String KEY_STEP4_COMMENT= "last_step_comment";
	private static final String KEY_STEP4_IMAGE= "last_step_img";
	private static final String KEY_GENDER= "gender";
	private static final String KEY_POSTAL_CODE= "postal_code";
	private static final String KEY_EXTRA_VERIFICATION_INSU_DESC= "assurance_desc";
	private static final String KEY_MISSION_IMAGE= "mission_images";
	private static final String KEY_STEPS1_TIMES = "steps1_times";
	private static final String KEY_STEPS2_TIMES = "steps2_times";
	private static final String KEY_STEPS3_TIMES = "steps3_times";
	private static final String KEY_STEPS4_TIMES = "steps4_times";
	private static final String KEY_STEPS4_RATE = "steps4_rate";
	private static final String KEY_STEPS4_REVIEWS = "steps4_review";


	private static final String KEY_SESSION_ID = "row_id";
	private static final String KEY_SESSION_EVENT_ID= "id";
	private static final String KEY_SESSION_KM = "km";
	private static final String KEY_SESSION_MONTH= "month";
	private static final String KEY_SESSION_YEAR= "year";
	private static final String KEY_SESSION_COMMENT= "comment";
	private static final String KEY_SESSION_DMAGE_IMAGE= "damge_image";
	private static final String KEY_SESSION_DMAGE_IMAGE_arr= "damge_image_arr";
	private static final String KEY_SESSION_IS_RAS= "is_ras";
	private static final String KEY_SESSION_DATE_REQUIRD= "is_date_requird";
	private static final String KEY_SESSION_SIGNATURE_IMAGE= "signature_image";
	private static final String KEY_SESSION_SAEVAY_DATE= "survey_date";
	private static final String KEY_SESSION_DOC1_IMAGE= "doc_image1";
	private static final String KEY_SESSION_DOC2_IMAGE= "doc_image2";
	private static final String KEY_SESSION_DOC3_IMAGE= "doc_image3";
	private static final String KEY_SESSION_DOC4_IMAGE= "doc_image4";
	private static final String KEY_SESSION_MISSION_IMAGE= "mission_images";



	public DatabaseHandler(Context context) {
		super(context, DATABASE_NAME, null, DATABASE_VERSION);
	}

	// Creating Tables
	@Override
	public void onCreate(SQLiteDatabase db)
	{
		String CREATE_CONTACTS_TABLE = "CREATE TABLE " + TABLE_EVENTS + "("
				+ KEY_ID + " INTEGER PRIMARY KEY,"
				+ KEY_EVENT_ID + " TEXT,"
				+ KEY_USER_ID + " TEXT,"
				+ KEY_TYPE + " TEXT,"
				+ KEY_MESSAGE + " TEXT,"
				+ KEY_LOG_TYPE + " TEXT,"
				+ KEY_START_DATE + " TEXT,"
				+ KEY_END_DATE + " TEXT,"
				+ KEY_EVENT_TYPE + " TEXT,"
				+ KEY_TECHNICIAN_ID + " TEXT,"
				+ KEY_CURRENT_STEPS + " TEXT,"
				+ KEY_IS_OTHER_EVENT_WORK + " TEXT,"
				+ KEY_TECHNICIAN_WORK + " TEXT,"
				+ KEY_VITRAGE_NAME + " TEXT,"
				+ KEY_EXTRA_SCHEDULE_TITLE + " TEXT,"
				+ KEY_EXTRA_LATITUDE + " TEXT,"
				+ KEY_EXTRA_LONGITUDE + " TEXT,"
				+ KEY_EXTRA_DOSSIER_ID + " TEXT,"
				+ KEY_EXTRA_ADDRESS_INTERVENTION + " TEXT,"
				+ KEY_CONTACT_FIRSTNAME + " TEXT,"
				+ KEY_CONTACT_LASTNAME + " TEXT,"
				+ KEY_CONTACT_COMPANY + " TEXT,"
				+ KEY_CONTACT_EMAIL + " TEXT,"
				+ KEY_CONTACT_PHONE + " TEXT,"
				+ KEY_CONTACT_STREET1 + " TEXT,"
				+ KEY_CONTACT_CITY + " TEXT,"
				+ KEY_CONTACT_STATE + " TEXT,"
				+ KEY_CONTACT_COUNTRY + " TEXT,"
				+ KEY_EXTRA_DATA_IMMATRICULATION + " TEXT,"
				+ KEY_EXTRA_DATA_MARQUE + " TEXT,"
				+ KEY_EXTRA_DATA_MODEL + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_ID + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_GREEN_CARD + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_GRAY_CARD + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_DOCUMENT + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_CHECK + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_CHECK_VALUE + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_INSU_NUMBER + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE + " TEXT,"
				+ KEY_AS_BEFORE_DOC_LIST_PDF_NAME + " TEXT,"
				+ KEY_AS_BEFORE_DOC_LIST_PDF_URL + " TEXT,"
				+ KEY_IS_UPDATABLE + " TEXT,"
				+ KEY_STEPS1 + " TEXT,"
				+ KEY_STEPS2 + " TEXT,"
				+ KEY_STEPS3 + " TEXT,"
				+ KEY_STEPS4 + " TEXT,"
				+ KEY_STEPS5 + " TEXT,"
				+ KEY_KM + " TEXT,"
				+ KEY_MONTH + " TEXT,"
				+ KEY_YEAR + " TEXT,"
				+ KEY_COMMENT + " TEXT,"
				+ KEY_DMAGE_IMAGE + " TEXT,"
				+ KEY_DMAGE_IMAGE_arr + " TEXT,"
				+ KEY_IS_RAS + " TEXT,"
				+ KEY_DATE_REQUIRD + " TEXT,"
				+ KEY_SIGNATURE_IMAGE + " TEXT,"
				+ KEY_DOC1_IMAGE + " TEXT,"
				+ KEY_DOC2_IMAGE + " TEXT,"
				+ KEY_DOC3_IMAGE + " TEXT,"
				+ KEY_DOC4_IMAGE + " TEXT,"
				+ KEY_SAEVAY_DATE + " TEXT,"
				+ KEY_FILTER_BY_DATE + " TEXT,"
				+ KEY_STEP4_COMMENT + " TEXT,"
				+ KEY_STEP4_IMAGE + " TEXT,"
				+ KEY_GENDER + " TEXT,"
				+ KEY_POSTAL_CODE + " TEXT,"
				+ KEY_EXTRA_VERIFICATION_INSU_DESC + " TEXT,"
				+ KEY_MISSION_IMAGE + " TEXT,"
				+ KEY_STEPS1_TIMES + " TEXT,"
				+ KEY_STEPS2_TIMES + " TEXT,"
				+ KEY_STEPS3_TIMES + " TEXT,"
				+ KEY_STEPS4_TIMES + " TEXT,"
				+ KEY_STEPS4_RATE + " TEXT,"
				+ KEY_STEPS4_REVIEWS + " TEXT" + ")";

		db.execSQL(CREATE_CONTACTS_TABLE); //Total fiels =62




		String CREATE_SESSION_TABLE = "CREATE TABLE " + TABLE_STEP3_SESSION + "("
				+ KEY_SESSION_ID + " INTEGER PRIMARY KEY,"
				+ KEY_SESSION_EVENT_ID + " TEXT,"
				+ KEY_SESSION_KM + " TEXT,"
				+ KEY_SESSION_MONTH + " TEXT,"
				+ KEY_SESSION_YEAR + " TEXT,"
				+ KEY_SESSION_COMMENT + " TEXT,"
				+ KEY_SESSION_DMAGE_IMAGE + " TEXT,"
				+ KEY_SESSION_DMAGE_IMAGE_arr + " TEXT,"
				+ KEY_SESSION_IS_RAS + " TEXT,"
				+ KEY_SESSION_DATE_REQUIRD + " TEXT,"
				+ KEY_SESSION_SIGNATURE_IMAGE + " TEXT,"
				+ KEY_SESSION_SAEVAY_DATE + " TEXT,"
				+ KEY_SESSION_DOC1_IMAGE + " TEXT,"
				+ KEY_SESSION_DOC2_IMAGE + " TEXT,"
				+ KEY_SESSION_DOC3_IMAGE + " TEXT,"
				+ KEY_SESSION_DOC4_IMAGE + " TEXT,"
				+ KEY_SESSION_MISSION_IMAGE+ " TEXT" + ")";
		db.execSQL(CREATE_SESSION_TABLE); //Total fiels =62

	}

	// Upgrading database
	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		// Drop older table if existed
		db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTS);
		db.execSQL("DROP TABLE IF EXISTS " + TABLE_STEP3_SESSION);

		// Create tables again
		onCreate(db);
	}

	/**
	 * All CRUD(Create, Read, Update, Delete) Operations
	 */

	// Adding new contact
	public void addJobs(beanJobs objJob) {
		SQLiteDatabase db = this.getWritableDatabase();


		ContentValues values = new ContentValues();
		values.put(KEY_EVENT_ID, objJob.getId());
		values.put(KEY_USER_ID, objJob.getUser_id());
		values.put(KEY_TYPE, objJob.getType());
		values.put(KEY_MESSAGE, objJob.getMessage());
		values.put(KEY_LOG_TYPE, objJob.getLog_type());
		values.put(KEY_START_DATE, objJob.getStart_date());
		values.put(KEY_END_DATE, objJob.getEnd_date());
		values.put(KEY_EVENT_TYPE, objJob.getEvent_type());
		values.put(KEY_TECHNICIAN_ID, objJob.getTechnician_id());
		values.put(KEY_CURRENT_STEPS, objJob.getCurrent_steps());
		values.put(KEY_IS_OTHER_EVENT_WORK, objJob.getIs_other_event_work());
		values.put(KEY_TECHNICIAN_WORK, objJob.getIs_technician_work());
		values.put(KEY_VITRAGE_NAME, objJob.getVitrage_name());
		values.put(KEY_EXTRA_SCHEDULE_TITLE, objJob.getSchedule_title());
		values.put(KEY_EXTRA_LATITUDE, objJob.getLat());
		values.put(KEY_EXTRA_LONGITUDE, objJob.getLng());
		values.put(KEY_EXTRA_DOSSIER_ID, objJob.getDossier_id());
		values.put(KEY_EXTRA_ADDRESS_INTERVENTION, objJob.getAdresse_intervention());
		values.put(KEY_CONTACT_FIRSTNAME, objJob.getFirst_name());
		values.put(KEY_CONTACT_LASTNAME, objJob.getLast_name());
		values.put(KEY_CONTACT_COMPANY, objJob.getCompany());
		values.put(KEY_CONTACT_EMAIL, objJob.getEmail());
		values.put(KEY_CONTACT_PHONE, objJob.getPhone());
		values.put(KEY_CONTACT_STREET1, objJob.getStreet_1());
		values.put(KEY_CONTACT_CITY, objJob.getCity());
		values.put(KEY_CONTACT_STATE, objJob.getState());
		values.put(KEY_CONTACT_COUNTRY, objJob.getCountry());
		values.put(KEY_EXTRA_DATA_IMMATRICULATION, objJob.getImmatriculation());
		values.put(KEY_EXTRA_DATA_MARQUE, objJob.getMarque());
		values.put(KEY_EXTRA_DATA_MODEL, objJob.getModele());
		values.put(KEY_EXTRA_VERIFICATION_ID, objJob.getId_intervention());
		values.put(KEY_EXTRA_VERIFICATION_GREEN_CARD, objJob.getGreen_card());
		values.put(KEY_EXTRA_VERIFICATION_GRAY_CARD, objJob.getGray_card());
		values.put(KEY_EXTRA_VERIFICATION_DOCUMENT, objJob.getAnother_document());
		values.put(KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE, objJob.getAnother_document_value());
		values.put(KEY_EXTRA_VERIFICATION_CHECK, objJob.getGet_check());
		values.put(KEY_EXTRA_VERIFICATION_CHECK_VALUE, objJob.getGet_check_value());
		values.put(KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION, objJob.getCheck_desc());
		values.put(KEY_EXTRA_VERIFICATION_INSU_NUMBER, objJob.getInsurance_number());
		values.put(KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE, objJob.getInsurance_number_value());
		values.put(KEY_AS_BEFORE_DOC_LIST_PDF_NAME, objJob.getPdf_name());
		values.put(KEY_AS_BEFORE_DOC_LIST_PDF_URL, objJob.getPdf_url());
		values.put(KEY_IS_UPDATABLE, objJob.getIs_updatable());
		values.put(KEY_STEPS1, objJob.getStep1());
		values.put(KEY_STEPS2, objJob.getStep2());
		values.put(KEY_STEPS3, objJob.getStep3());
		values.put(KEY_STEPS4, objJob.getStep4());
		values.put(KEY_STEPS5, objJob.getStep5());
		values.put(KEY_KM, objJob.getKm());
		values.put(KEY_MONTH, objJob.getMonth());
		values.put(KEY_YEAR, objJob.getYear());
		values.put(KEY_COMMENT, objJob.getComment());
		values.put(KEY_DMAGE_IMAGE, objJob.getDamge_image());
		values.put(KEY_DMAGE_IMAGE_arr, objJob.getDamge_image_arr());
		values.put(KEY_IS_RAS, objJob.getIs_ras());
		values.put(KEY_DATE_REQUIRD, objJob.getIs_date_requird());
		values.put(KEY_SIGNATURE_IMAGE, objJob.getIs_signature_image());
		values.put(KEY_DOC1_IMAGE, objJob.getDoc_image1());
		values.put(KEY_DOC2_IMAGE, objJob.getDoc_image2());
		values.put(KEY_DOC3_IMAGE, objJob.getDoc_image3());
		values.put(KEY_DOC4_IMAGE, objJob.getDoc_image4());
		values.put(KEY_SAEVAY_DATE, objJob.getSarvay_date());
		values.put(KEY_FILTER_BY_DATE, objJob.getFilterbyDate());
		values.put(KEY_STEP4_COMMENT, objJob.getLast_step_comment());
		values.put(KEY_STEP4_IMAGE, objJob.getLast_step_image());
		values.put(KEY_GENDER, objJob.getGender());
		values.put(KEY_POSTAL_CODE, objJob.getPostal_code());
		values.put(KEY_EXTRA_VERIFICATION_INSU_DESC, objJob.getAssurance_desc());
		values.put(KEY_MISSION_IMAGE, objJob.getMission_images());
		values.put(KEY_STEPS1_TIMES, objJob.getSteps1_times());
		values.put(KEY_STEPS2_TIMES, objJob.getSteps2_times());
		values.put(KEY_STEPS3_TIMES, objJob.getSteps3_times());
		values.put(KEY_STEPS4_TIMES, objJob.getSteps4_times());
		values.put(KEY_STEPS4_RATE, objJob.getSteps4_rate());
		values.put(KEY_STEPS4_REVIEWS, objJob.getSteps4_reviews());


		// Inserting Row
		db.insert(TABLE_EVENTS, null, values);
		db.close(); // Closing database connection
	}
//
	// Getting single contact
	public  List<beanJobs> getJobsByDate(String strdate)
	{
		SQLiteDatabase db = this.getReadableDatabase();
		List<beanJobs> arrJobList = new ArrayList<beanJobs>();

		Cursor cursor = db.query(TABLE_EVENTS, new String[] { KEY_ID,
						KEY_EVENT_ID, KEY_USER_ID,KEY_TYPE, KEY_MESSAGE, KEY_LOG_TYPE,KEY_START_DATE, KEY_END_DATE, KEY_EVENT_TYPE,KEY_TECHNICIAN_ID, KEY_CURRENT_STEPS,
						KEY_IS_OTHER_EVENT_WORK,KEY_TECHNICIAN_WORK, KEY_VITRAGE_NAME,KEY_EXTRA_SCHEDULE_TITLE,KEY_EXTRA_LATITUDE, KEY_EXTRA_LONGITUDE,KEY_EXTRA_DOSSIER_ID,KEY_EXTRA_ADDRESS_INTERVENTION,
						KEY_CONTACT_FIRSTNAME,KEY_CONTACT_LASTNAME,KEY_CONTACT_COMPANY, KEY_CONTACT_EMAIL,KEY_CONTACT_PHONE,KEY_CONTACT_STREET1, KEY_CONTACT_CITY,KEY_CONTACT_STATE,KEY_CONTACT_COUNTRY,
						KEY_EXTRA_DATA_IMMATRICULATION,KEY_EXTRA_DATA_MARQUE,KEY_EXTRA_DATA_MODEL, KEY_EXTRA_VERIFICATION_ID,KEY_EXTRA_VERIFICATION_GREEN_CARD,KEY_EXTRA_VERIFICATION_GRAY_CARD,
						KEY_EXTRA_VERIFICATION_DOCUMENT,KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE,KEY_EXTRA_VERIFICATION_CHECK, KEY_EXTRA_VERIFICATION_CHECK_VALUE,KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION,
						KEY_EXTRA_VERIFICATION_INSU_NUMBER, KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE,KEY_AS_BEFORE_DOC_LIST_PDF_NAME,KEY_AS_BEFORE_DOC_LIST_PDF_URL,KEY_IS_UPDATABLE,KEY_STEPS1,KEY_STEPS2,
						KEY_STEPS3,KEY_STEPS4,KEY_STEPS5,KEY_KM, KEY_MONTH,KEY_YEAR,KEY_COMMENT,KEY_DMAGE_IMAGE, KEY_DMAGE_IMAGE_arr,KEY_IS_RAS,KEY_DATE_REQUIRD,KEY_SIGNATURE_IMAGE,
						KEY_DOC1_IMAGE,KEY_DOC2_IMAGE,KEY_DOC3_IMAGE,KEY_DOC4_IMAGE,KEY_SAEVAY_DATE,KEY_FILTER_BY_DATE,KEY_STEP4_COMMENT,KEY_STEP4_IMAGE,KEY_GENDER,KEY_POSTAL_CODE,
						KEY_EXTRA_VERIFICATION_INSU_DESC,KEY_MISSION_IMAGE,KEY_STEPS1_TIMES,KEY_STEPS2_TIMES,KEY_STEPS3_TIMES,KEY_STEPS4_TIMES,KEY_STEPS4_RATE,KEY_STEPS4_REVIEWS}, KEY_FILTER_BY_DATE + "=?",
				new String[] { String.valueOf(strdate) }, null, null, null, null);

		if (cursor != null)
		{
			if (cursor.moveToFirst())
			{
				do {
					beanJobs objJob = new beanJobs();

					objJob.setRow_id(Integer.parseInt(cursor.getString(0)));
					objJob.setId(cursor.getString(1));
					objJob.setUser_id(cursor.getString(2));
					objJob.setType(cursor.getString(3));
					objJob.setMessage(cursor.getString(4));
					objJob.setLog_type(cursor.getString(5));
					objJob.setStart_date(cursor.getString(6));
					objJob.setEnd_date(cursor.getString(7));
					objJob.setEvent_type(cursor.getString(8));
					objJob.setTechnician_id(cursor.getString(9));
					objJob.setCurrent_steps(cursor.getString(10));
					objJob.setIs_other_event_work(cursor.getString(11));
					objJob.setIs_technician_work(cursor.getString(12));
					objJob.setVitrage_name(cursor.getString(13));
					objJob.setSchedule_title(cursor.getString(14));
					objJob.setLat(cursor.getString(15));
					objJob.setLng(cursor.getString(16));
					objJob.setDossier_id(cursor.getString(17));
					objJob.setAdresse_intervention(cursor.getString(18));
					objJob.setFirst_name(cursor.getString(19));
					objJob.setLast_name(cursor.getString(20));
					objJob.setCompany(cursor.getString(21));
					objJob.setEmail(cursor.getString(22));
					objJob.setPhone(cursor.getString(23));
					objJob.setStreet_1(cursor.getString(24));
					objJob.setCity(cursor.getString(25));
					objJob.setState(cursor.getString(26));
					objJob.setCountry(cursor.getString(27));
					objJob.setImmatriculation(cursor.getString(28));
					objJob.setMarque(cursor.getString(29));
					objJob.setModele(cursor.getString(30));
					objJob.setId_intervention(cursor.getString(31));
					objJob.setGreen_card(cursor.getString(32));
					objJob.setGray_card(cursor.getString(33));
					objJob.setAnother_document(cursor.getString(34));
					objJob.setAnother_document_value(cursor.getString(35));
					objJob.setGet_check(cursor.getString(36));
					objJob.setGet_check_value(cursor.getString(37));
					objJob.setCheck_desc(cursor.getString(38));
					objJob.setInsurance_number(cursor.getString(39));
					objJob.setInsurance_number_value(cursor.getString(40));
					objJob.setPdf_name(cursor.getString(41));
					objJob.setPdf_url(cursor.getString(42));
					objJob.setIs_updatable(cursor.getString(43));
					objJob.setStep1(cursor.getString(44));
					objJob.setStep2(cursor.getString(45));
					objJob.setStep3(cursor.getString(46));
					objJob.setStep4(cursor.getString(47));
					objJob.setStep5(cursor.getString(48));
					objJob.setKm(cursor.getString(49));
					objJob.setMonth(cursor.getString(50));
					objJob.setYear(cursor.getString(51));
					objJob.setComment(cursor.getString(52));
					objJob.setDamge_image(cursor.getString(53));
					objJob.setDamge_image_arr(cursor.getString(54));
					objJob.setIs_ras(cursor.getString(55));
					objJob.setIs_date_requird(cursor.getString(56));
					objJob.setIs_signature_image(cursor.getString(57));
					objJob.setDoc_image1(cursor.getString(58));
					objJob.setDoc_image2(cursor.getString(59));
					objJob.setDoc_image3(cursor.getString(60));
					objJob.setDoc_image4(cursor.getString(61));
					objJob.setSarvay_date(cursor.getString(62));
					objJob.setFilterbyDate(cursor.getString(63));
					objJob.setLast_step_comment(cursor.getString(64));
					objJob.setLast_step_image(cursor.getString(65));
					objJob.setGender(cursor.getString(66));
					objJob.setPostal_code(cursor.getString(67));
					objJob.setAssurance_desc(cursor.getString(68));
					objJob.setMission_images(cursor.getString(69));
					objJob.setSteps1_times(cursor.getString(70));
					objJob.setSteps2_times(cursor.getString(71));
					objJob.setSteps3_times(cursor.getString(72));
					objJob.setSteps4_times(cursor.getString(73));
					objJob.setSteps4_rate(cursor.getString(74));
					objJob.setSteps4_reviews(cursor.getString(75));

					arrJobList.add(objJob);
				} while (cursor.moveToNext());
			}
		}

		return arrJobList;
	}


	public  List<beanJobs> getUpdateNeededForLive(String isUpdatable)
	{
		SQLiteDatabase db = this.getReadableDatabase();
		List<beanJobs> arrJobList = new ArrayList<beanJobs>();

		Cursor cursor = db.query(TABLE_EVENTS, new String[] { KEY_ID,
						KEY_EVENT_ID, KEY_USER_ID,KEY_TYPE, KEY_MESSAGE, KEY_LOG_TYPE,KEY_START_DATE, KEY_END_DATE, KEY_EVENT_TYPE,KEY_TECHNICIAN_ID, KEY_CURRENT_STEPS,
						KEY_IS_OTHER_EVENT_WORK,KEY_TECHNICIAN_WORK, KEY_VITRAGE_NAME,KEY_EXTRA_SCHEDULE_TITLE,KEY_EXTRA_LATITUDE, KEY_EXTRA_LONGITUDE,KEY_EXTRA_DOSSIER_ID,KEY_EXTRA_ADDRESS_INTERVENTION,
						KEY_CONTACT_FIRSTNAME,KEY_CONTACT_LASTNAME,KEY_CONTACT_COMPANY, KEY_CONTACT_EMAIL,KEY_CONTACT_PHONE,KEY_CONTACT_STREET1, KEY_CONTACT_CITY,KEY_CONTACT_STATE,KEY_CONTACT_COUNTRY,
						KEY_EXTRA_DATA_IMMATRICULATION,KEY_EXTRA_DATA_MARQUE,KEY_EXTRA_DATA_MODEL, KEY_EXTRA_VERIFICATION_ID,KEY_EXTRA_VERIFICATION_GREEN_CARD,KEY_EXTRA_VERIFICATION_GRAY_CARD,
						KEY_EXTRA_VERIFICATION_DOCUMENT,KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE,KEY_EXTRA_VERIFICATION_CHECK, KEY_EXTRA_VERIFICATION_CHECK_VALUE,KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION,
						KEY_EXTRA_VERIFICATION_INSU_NUMBER, KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE,KEY_AS_BEFORE_DOC_LIST_PDF_NAME,KEY_AS_BEFORE_DOC_LIST_PDF_URL,KEY_IS_UPDATABLE,KEY_STEPS1,KEY_STEPS2,
						KEY_STEPS3,KEY_STEPS4,KEY_STEPS5,KEY_KM, KEY_MONTH,KEY_YEAR,KEY_COMMENT,KEY_DMAGE_IMAGE, KEY_DMAGE_IMAGE_arr,KEY_IS_RAS,KEY_DATE_REQUIRD,KEY_SIGNATURE_IMAGE,
						KEY_DOC1_IMAGE,KEY_DOC2_IMAGE,KEY_DOC3_IMAGE,KEY_DOC4_IMAGE,KEY_SAEVAY_DATE,KEY_FILTER_BY_DATE,KEY_STEP4_COMMENT,KEY_STEP4_IMAGE,KEY_GENDER,KEY_POSTAL_CODE,
						KEY_EXTRA_VERIFICATION_INSU_DESC,KEY_MISSION_IMAGE,KEY_STEPS1_TIMES,KEY_STEPS2_TIMES,KEY_STEPS3_TIMES,KEY_STEPS4_TIMES,KEY_STEPS4_RATE,KEY_STEPS4_REVIEWS}, KEY_IS_UPDATABLE + "=?",
				new String[] { String.valueOf(isUpdatable) }, null, null, null, null);

		if (cursor != null)
		{
			if (cursor.moveToFirst())
			{
				do {
					beanJobs objJob = new beanJobs();

					objJob.setRow_id(Integer.parseInt(cursor.getString(0)));
					objJob.setId(cursor.getString(1));
					objJob.setUser_id(cursor.getString(2));
					objJob.setType(cursor.getString(3));
					objJob.setMessage(cursor.getString(4));
					objJob.setLog_type(cursor.getString(5));
					objJob.setStart_date(cursor.getString(6));
					objJob.setEnd_date(cursor.getString(7));
					objJob.setEvent_type(cursor.getString(8));
					objJob.setTechnician_id(cursor.getString(9));
					objJob.setCurrent_steps(cursor.getString(10));
					objJob.setIs_other_event_work(cursor.getString(11));
					objJob.setIs_technician_work(cursor.getString(12));
					objJob.setVitrage_name(cursor.getString(13));
					objJob.setSchedule_title(cursor.getString(14));
					objJob.setLat(cursor.getString(15));
					objJob.setLng(cursor.getString(16));
					objJob.setDossier_id(cursor.getString(17));
					objJob.setAdresse_intervention(cursor.getString(18));
					objJob.setFirst_name(cursor.getString(19));
					objJob.setLast_name(cursor.getString(20));
					objJob.setCompany(cursor.getString(21));
					objJob.setEmail(cursor.getString(22));
					objJob.setPhone(cursor.getString(23));
					objJob.setStreet_1(cursor.getString(24));
					objJob.setCity(cursor.getString(25));
					objJob.setState(cursor.getString(26));
					objJob.setCountry(cursor.getString(27));
					objJob.setImmatriculation(cursor.getString(28));
					objJob.setMarque(cursor.getString(29));
					objJob.setModele(cursor.getString(30));
					objJob.setId_intervention(cursor.getString(31));
					objJob.setGreen_card(cursor.getString(32));
					objJob.setGray_card(cursor.getString(33));
					objJob.setAnother_document(cursor.getString(34));
					objJob.setAnother_document_value(cursor.getString(35));
					objJob.setGet_check(cursor.getString(36));
					objJob.setGet_check_value(cursor.getString(37));
					objJob.setCheck_desc(cursor.getString(38));
					objJob.setInsurance_number(cursor.getString(39));
					objJob.setInsurance_number_value(cursor.getString(40));
					objJob.setPdf_name(cursor.getString(41));
					objJob.setPdf_url(cursor.getString(42));
					objJob.setIs_updatable(cursor.getString(43));
					objJob.setStep1(cursor.getString(44));
					objJob.setStep2(cursor.getString(45));
					objJob.setStep3(cursor.getString(46));
					objJob.setStep4(cursor.getString(47));
					objJob.setStep5(cursor.getString(48));
					objJob.setKm(cursor.getString(49));
					objJob.setMonth(cursor.getString(50));
					objJob.setYear(cursor.getString(51));
					objJob.setComment(cursor.getString(52));
					objJob.setDamge_image(cursor.getString(53));
					objJob.setDamge_image_arr(cursor.getString(54));
					objJob.setIs_ras(cursor.getString(55));
					objJob.setIs_date_requird(cursor.getString(56));
					objJob.setIs_signature_image(cursor.getString(57));
					objJob.setDoc_image1(cursor.getString(58));
					objJob.setDoc_image2(cursor.getString(59));
					objJob.setDoc_image3(cursor.getString(60));
					objJob.setDoc_image4(cursor.getString(61));
					objJob.setSarvay_date(cursor.getString(62));
					objJob.setFilterbyDate(cursor.getString(63));
					objJob.setLast_step_comment(cursor.getString(64));
					objJob.setLast_step_image(cursor.getString(65));
					objJob.setGender(cursor.getString(66));
					objJob.setPostal_code(cursor.getString(67));
					objJob.setAssurance_desc(cursor.getString(68));
					objJob.setMission_images(cursor.getString(69));
					objJob.setSteps1_times(cursor.getString(70));
					objJob.setSteps2_times(cursor.getString(71));
					objJob.setSteps3_times(cursor.getString(72));
					objJob.setSteps4_times(cursor.getString(73));
					objJob.setSteps4_rate(cursor.getString(74));
					objJob.setSteps4_reviews(cursor.getString(75));

					arrJobList.add(objJob);
				} while (cursor.moveToNext());
			}
		}

		return arrJobList;
	}




	public List<beanJobs> getAllJobs()
	{
		List<beanJobs> arrJobList = new ArrayList<beanJobs>();

		String selectQuery = "SELECT  * FROM " + TABLE_EVENTS;

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		if (cursor.moveToFirst()) {
			do {
				beanJobs objJob = new beanJobs();

				objJob.setRow_id(Integer.parseInt(cursor.getString(0)));
				objJob.setId(cursor.getString(1));
				objJob.setUser_id(cursor.getString(2));
				objJob.setType(cursor.getString(3));
				objJob.setMessage(cursor.getString(4));
				objJob.setLog_type(cursor.getString(5));
				objJob.setStart_date(cursor.getString(6));
				objJob.setEnd_date(cursor.getString(7));
				objJob.setEvent_type(cursor.getString(8));
				objJob.setTechnician_id(cursor.getString(9));
				objJob.setCurrent_steps(cursor.getString(10));
				objJob.setIs_other_event_work(cursor.getString(11));
				objJob.setIs_technician_work(cursor.getString(12));
				objJob.setVitrage_name(cursor.getString(13));
				objJob.setSchedule_title(cursor.getString(14));
				objJob.setLat(cursor.getString(15));
				objJob.setLng(cursor.getString(16));
				objJob.setDossier_id(cursor.getString(17));
				objJob.setAdresse_intervention(cursor.getString(18));
				objJob.setFirst_name(cursor.getString(19));
				objJob.setLast_name(cursor.getString(20));
				objJob.setCompany(cursor.getString(21));
				objJob.setEmail(cursor.getString(22));
				objJob.setPhone(cursor.getString(23));
				objJob.setStreet_1(cursor.getString(24));
				objJob.setCity(cursor.getString(25));
				objJob.setState(cursor.getString(26));
				objJob.setCountry(cursor.getString(27));
				objJob.setImmatriculation(cursor.getString(28));
				objJob.setMarque(cursor.getString(29));
				objJob.setModele(cursor.getString(30));
				objJob.setId_intervention(cursor.getString(31));
				objJob.setGreen_card(cursor.getString(32));
				objJob.setGray_card(cursor.getString(33));
				objJob.setAnother_document(cursor.getString(34));
				objJob.setAnother_document_value(cursor.getString(35));
				objJob.setGet_check(cursor.getString(36));
				objJob.setGet_check_value(cursor.getString(37));
				objJob.setCheck_desc(cursor.getString(38));
				objJob.setInsurance_number(cursor.getString(39));
				objJob.setInsurance_number_value(cursor.getString(40));
				objJob.setPdf_name(cursor.getString(41));
				objJob.setPdf_url(cursor.getString(42));
				objJob.setIs_updatable(cursor.getString(43));
				objJob.setStep1(cursor.getString(44));
				objJob.setStep2(cursor.getString(45));
				objJob.setStep3(cursor.getString(46));
				objJob.setStep4(cursor.getString(47));
				objJob.setStep5(cursor.getString(48));
				objJob.setKm(cursor.getString(49));
				objJob.setMonth(cursor.getString(50));
				objJob.setYear(cursor.getString(51));
				objJob.setComment(cursor.getString(52));
				objJob.setDamge_image(cursor.getString(53));
				objJob.setDamge_image_arr(cursor.getString(54));
				objJob.setIs_ras(cursor.getString(55));
				objJob.setIs_date_requird(cursor.getString(56));
				objJob.setIs_signature_image(cursor.getString(57));
				objJob.setDoc_image1(cursor.getString(58));
				objJob.setDoc_image2(cursor.getString(59));
				objJob.setDoc_image3(cursor.getString(60));
				objJob.setDoc_image4(cursor.getString(61));
				objJob.setSarvay_date(cursor.getString(62));
				objJob.setFilterbyDate(cursor.getString(63));
				objJob.setLast_step_comment(cursor.getString(64));
				objJob.setLast_step_image(cursor.getString(65));
				objJob.setGender(cursor.getString(66));
				objJob.setPostal_code(cursor.getString(67));
				objJob.setAssurance_desc(cursor.getString(68));
				objJob.setMission_images(cursor.getString(69));
				objJob.setSteps1_times(cursor.getString(70));
				objJob.setSteps2_times(cursor.getString(71));
				objJob.setSteps3_times(cursor.getString(72));
				objJob.setSteps4_times(cursor.getString(73));
				objJob.setSteps4_rate(cursor.getString(74));
				objJob.setSteps4_reviews(cursor.getString(75));

				arrJobList.add(objJob);
			} while (cursor.moveToNext());
		}

		// return contact list
		return arrJobList;
	}

	public  beanJobs getSingleJob(int id)
	{
		SQLiteDatabase db = this.getReadableDatabase();

		Cursor cursor = db.query(TABLE_EVENTS, new String[] { KEY_ID,
						KEY_EVENT_ID, KEY_USER_ID,KEY_TYPE, KEY_MESSAGE, KEY_LOG_TYPE,KEY_START_DATE, KEY_END_DATE, KEY_EVENT_TYPE,KEY_TECHNICIAN_ID, KEY_CURRENT_STEPS,
						KEY_IS_OTHER_EVENT_WORK,KEY_TECHNICIAN_WORK, KEY_VITRAGE_NAME,KEY_EXTRA_SCHEDULE_TITLE,KEY_EXTRA_LATITUDE, KEY_EXTRA_LONGITUDE,KEY_EXTRA_DOSSIER_ID,KEY_EXTRA_ADDRESS_INTERVENTION,
						KEY_CONTACT_FIRSTNAME,KEY_CONTACT_LASTNAME,KEY_CONTACT_COMPANY, KEY_CONTACT_EMAIL,KEY_CONTACT_PHONE,KEY_CONTACT_STREET1, KEY_CONTACT_CITY,KEY_CONTACT_STATE,KEY_CONTACT_COUNTRY,
						KEY_EXTRA_DATA_IMMATRICULATION,KEY_EXTRA_DATA_MARQUE,KEY_EXTRA_DATA_MODEL, KEY_EXTRA_VERIFICATION_ID,KEY_EXTRA_VERIFICATION_GREEN_CARD,KEY_EXTRA_VERIFICATION_GRAY_CARD,
						KEY_EXTRA_VERIFICATION_DOCUMENT,KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE,KEY_EXTRA_VERIFICATION_CHECK, KEY_EXTRA_VERIFICATION_CHECK_VALUE,KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION,
						KEY_EXTRA_VERIFICATION_INSU_NUMBER, KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE,KEY_AS_BEFORE_DOC_LIST_PDF_NAME,KEY_AS_BEFORE_DOC_LIST_PDF_URL,KEY_IS_UPDATABLE,KEY_STEPS1,KEY_STEPS2,
						KEY_STEPS3,KEY_STEPS4,KEY_STEPS5,KEY_KM, KEY_MONTH,KEY_YEAR,KEY_COMMENT,KEY_DMAGE_IMAGE, KEY_DMAGE_IMAGE_arr,KEY_IS_RAS,KEY_DATE_REQUIRD,KEY_SIGNATURE_IMAGE,
						KEY_DOC1_IMAGE,KEY_DOC2_IMAGE,KEY_DOC3_IMAGE,KEY_DOC4_IMAGE,KEY_SAEVAY_DATE,KEY_FILTER_BY_DATE,KEY_STEP4_COMMENT,KEY_STEP4_IMAGE,KEY_GENDER,KEY_POSTAL_CODE,
						KEY_EXTRA_VERIFICATION_INSU_DESC,KEY_MISSION_IMAGE,KEY_STEPS1_TIMES,KEY_STEPS2_TIMES,KEY_STEPS3_TIMES,KEY_STEPS4_TIMES,KEY_STEPS4_RATE,KEY_STEPS4_REVIEWS}, KEY_ID + "=?",
				new String[] { String.valueOf(id) }, null, null, null, null);
		if (cursor != null)
			cursor.moveToFirst();

		beanJobs contact = new beanJobs(Integer.parseInt(cursor.getString(0)),
				cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getString(7), cursor.getString(8), cursor.getString(9),
				cursor.getString(10),cursor.getString(11),cursor.getString(12),cursor.getString(13),cursor.getString(14),cursor.getString(15),cursor.getString(16),cursor.getString(17),cursor.getString(18),
				cursor.getString(19),cursor.getString(20),cursor.getString(21),cursor.getString(22),cursor.getString(23),cursor.getString(24),cursor.getString(25),cursor.getString(26),cursor.getString(27),
				cursor.getString(28),cursor.getString(29),cursor.getString(30),cursor.getString(31),cursor.getString(32),cursor.getString(33),cursor.getString(34),cursor.getString(35),cursor.getString(36),
				cursor.getString(37),cursor.getString(38),cursor.getString(39),cursor.getString(40),cursor.getString(41),cursor.getString(42),cursor.getString(43),cursor.getString(44),cursor.getString(45),
				cursor.getString(46),cursor.getString(47),cursor.getString(48),cursor.getString(49),cursor.getString(50),cursor.getString(51),cursor.getString(52),cursor.getString(53),cursor.getString(54),
				cursor.getString(55),cursor.getString(56),cursor.getString(57),cursor.getString(58),cursor.getString(59),cursor.getString(60),cursor.getString(61),cursor.getString(62),cursor.getString(63),
				cursor.getString(64),cursor.getString(65),cursor.getString(66),cursor.getString(67),cursor.getString(68),cursor.getString(69),cursor.getString(70),cursor.getString(71),cursor.getString(72),
				cursor.getString(73),cursor.getString(74),cursor.getString(75));

		return contact;
	}

	// Updating single contact
	public int updateJobs(beanJobs objJob) {
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		values.put(KEY_EVENT_ID, objJob.getId());
		values.put(KEY_USER_ID, objJob.getUser_id());
		values.put(KEY_TYPE, objJob.getType());
		values.put(KEY_MESSAGE, objJob.getMessage());
		values.put(KEY_LOG_TYPE, objJob.getLog_type());
		values.put(KEY_START_DATE, objJob.getStart_date());
		values.put(KEY_END_DATE, objJob.getEnd_date());
		values.put(KEY_EVENT_TYPE, objJob.getEvent_type());
		values.put(KEY_TECHNICIAN_ID, objJob.getTechnician_id());
		values.put(KEY_CURRENT_STEPS, objJob.getCurrent_steps());
		values.put(KEY_IS_OTHER_EVENT_WORK, objJob.getIs_other_event_work());
		values.put(KEY_TECHNICIAN_WORK, objJob.getIs_technician_work());
		values.put(KEY_VITRAGE_NAME, objJob.getVitrage_name());
		values.put(KEY_EXTRA_SCHEDULE_TITLE, objJob.getSchedule_title());
		values.put(KEY_EXTRA_LATITUDE, objJob.getLat());
		values.put(KEY_EXTRA_LONGITUDE, objJob.getLng());
		values.put(KEY_EXTRA_DOSSIER_ID, objJob.getDossier_id());
		values.put(KEY_EXTRA_ADDRESS_INTERVENTION, objJob.getAdresse_intervention());
		values.put(KEY_CONTACT_FIRSTNAME, objJob.getFirst_name());
		values.put(KEY_CONTACT_LASTNAME, objJob.getLast_name());
		values.put(KEY_CONTACT_COMPANY, objJob.getCompany());
		values.put(KEY_CONTACT_EMAIL, objJob.getEmail());
		values.put(KEY_CONTACT_PHONE, objJob.getPhone());
		values.put(KEY_CONTACT_STREET1, objJob.getStreet_1());
		values.put(KEY_CONTACT_CITY, objJob.getCity());
		values.put(KEY_CONTACT_STATE, objJob.getState());
		values.put(KEY_CONTACT_COUNTRY, objJob.getCountry());
		values.put(KEY_EXTRA_DATA_IMMATRICULATION, objJob.getImmatriculation());
		values.put(KEY_EXTRA_DATA_MARQUE, objJob.getMarque());
		values.put(KEY_EXTRA_DATA_MODEL, objJob.getModele());
		values.put(KEY_EXTRA_VERIFICATION_ID, objJob.getId_intervention());
		values.put(KEY_EXTRA_VERIFICATION_GREEN_CARD, objJob.getGreen_card());
		values.put(KEY_EXTRA_VERIFICATION_GRAY_CARD, objJob.getGray_card());
		values.put(KEY_EXTRA_VERIFICATION_DOCUMENT, objJob.getAnother_document());
		values.put(KEY_EXTRA_VERIFICATION_DOCUMENT_VALUE, objJob.getAnother_document_value());
		values.put(KEY_EXTRA_VERIFICATION_CHECK, objJob.getGet_check());
		values.put(KEY_EXTRA_VERIFICATION_CHECK_VALUE, objJob.getGet_check_value());
		values.put(KEY_EXTRA_VERIFICATION_CHECK_DISCRIPTION, objJob.getCheck_desc());
		values.put(KEY_EXTRA_VERIFICATION_INSU_NUMBER, objJob.getInsurance_number());
		values.put(KEY_EXTRA_VERIFICATION_INSU_NUMBER_VALUE, objJob.getInsurance_number_value());
		values.put(KEY_AS_BEFORE_DOC_LIST_PDF_NAME, objJob.getPdf_name());
		values.put(KEY_AS_BEFORE_DOC_LIST_PDF_URL, objJob.getPdf_url());
		values.put(KEY_IS_UPDATABLE, objJob.getIs_updatable());
		values.put(KEY_STEPS1, objJob.getStep1());
		values.put(KEY_STEPS2, objJob.getStep2());
		values.put(KEY_STEPS3, objJob.getStep3());
		values.put(KEY_STEPS4, objJob.getStep4());
		values.put(KEY_STEPS5, objJob.getStep5());
		values.put(KEY_KM, objJob.getKm());
		values.put(KEY_MONTH, objJob.getMonth());
		values.put(KEY_YEAR, objJob.getYear());
		values.put(KEY_COMMENT, objJob.getComment());
		values.put(KEY_DMAGE_IMAGE, objJob.getDamge_image());
		values.put(KEY_DMAGE_IMAGE_arr, objJob.getDamge_image_arr());
		values.put(KEY_IS_RAS, objJob.getIs_ras());
		values.put(KEY_DATE_REQUIRD, objJob.getIs_date_requird());
		values.put(KEY_SIGNATURE_IMAGE, objJob.getIs_signature_image());
		values.put(KEY_DOC1_IMAGE, objJob.getDoc_image1());
		values.put(KEY_DOC2_IMAGE, objJob.getDoc_image2());
		values.put(KEY_DOC3_IMAGE, objJob.getDoc_image3());
		values.put(KEY_DOC4_IMAGE, objJob.getDoc_image4());
		values.put(KEY_SAEVAY_DATE, objJob.getSarvay_date());
		values.put(KEY_FILTER_BY_DATE, objJob.getFilterbyDate());
		values.put(KEY_STEP4_COMMENT, objJob.getLast_step_comment());
		values.put(KEY_STEP4_IMAGE, objJob.getLast_step_image());
		values.put(KEY_GENDER, objJob.getGender());
		values.put(KEY_POSTAL_CODE, objJob.getPostal_code());
		values.put(KEY_EXTRA_VERIFICATION_INSU_DESC, objJob.getAssurance_desc());
		values.put(KEY_MISSION_IMAGE, objJob.getMission_images());
		values.put(KEY_STEPS1_TIMES, objJob.getSteps1_times());
		values.put(KEY_STEPS2_TIMES, objJob.getSteps2_times());
		values.put(KEY_STEPS3_TIMES, objJob.getSteps3_times());
		values.put(KEY_STEPS4_TIMES, objJob.getSteps4_times());
		values.put(KEY_STEPS4_RATE, objJob.getSteps4_rate());
		values.put(KEY_STEPS4_REVIEWS, objJob.getSteps4_reviews());


		// updating row
		return db.update(TABLE_EVENTS, values, KEY_EVENT_ID + " = ?",
				new String[] { String.valueOf(objJob.getId()) });
	}

//	// Deleting single contact
	public void deleteJob(beanJobs contact) {
		SQLiteDatabase db = this.getWritableDatabase();
		db.delete(TABLE_EVENTS, KEY_ID + " = ?",
				new String[] { String.valueOf(contact.getRow_id()) });
		db.close();
	}


	public int getJobsCount() {
		String countQuery = "SELECT  * FROM " + TABLE_EVENTS;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		cursor.close();

		// return count
		return cursor.getCount();
	}






	///////////////////////////////////// SEssion Table ////////////////////////////////////



	public void addSessionJobs(beanJobs objJob) {
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		values.put(KEY_SESSION_EVENT_ID, objJob.getId());
		values.put(KEY_SESSION_KM, objJob.getKm());
		values.put(KEY_SESSION_MONTH, objJob.getMonth());
		values.put(KEY_SESSION_YEAR, objJob.getYear());
		values.put(KEY_SESSION_COMMENT, objJob.getComment());
		values.put(KEY_SESSION_DMAGE_IMAGE, objJob.getDamge_image());
		values.put(KEY_SESSION_DMAGE_IMAGE_arr, objJob.getDamge_image_arr());
		values.put(KEY_SESSION_IS_RAS, objJob.getIs_ras());
		values.put(KEY_SESSION_DATE_REQUIRD, objJob.getIs_date_requird());
		values.put(KEY_SESSION_SIGNATURE_IMAGE, objJob.getIs_signature_image());
		values.put(KEY_SESSION_SAEVAY_DATE, objJob.getSarvay_date());
		values.put(KEY_SESSION_DOC1_IMAGE, objJob.getDoc_image1());
		values.put(KEY_SESSION_DOC2_IMAGE, objJob.getDoc_image2());
		values.put(KEY_SESSION_DOC3_IMAGE, objJob.getDoc_image3());
		values.put(KEY_SESSION_DOC4_IMAGE, objJob.getDoc_image4());
		values.put(KEY_SESSION_MISSION_IMAGE, objJob.getMission_images());

		// Inserting Row
		db.insert(TABLE_STEP3_SESSION, null, values);
		db.close(); // Closing database connection
	}



	public  List<beanJobs> getSessionJobsByJOBId(String job_id)
	{
		SQLiteDatabase db = this.getReadableDatabase();
		List<beanJobs> arrJobList = new ArrayList<beanJobs>();

		Cursor cursor = db.query(TABLE_STEP3_SESSION, new String[] { KEY_SESSION_ID,
						KEY_SESSION_EVENT_ID,KEY_SESSION_KM, KEY_SESSION_MONTH,KEY_SESSION_YEAR,KEY_SESSION_COMMENT,KEY_SESSION_DMAGE_IMAGE,
						KEY_SESSION_DMAGE_IMAGE_arr,KEY_SESSION_IS_RAS,KEY_SESSION_DATE_REQUIRD,KEY_SESSION_SIGNATURE_IMAGE,KEY_SESSION_SAEVAY_DATE,
						KEY_SESSION_DOC1_IMAGE,KEY_SESSION_DOC2_IMAGE,KEY_SESSION_DOC3_IMAGE,KEY_SESSION_DOC4_IMAGE,KEY_SESSION_MISSION_IMAGE}, KEY_SESSION_EVENT_ID + "=?",
				new String[] { String.valueOf(job_id) }, null, null, null, null);

		if (cursor != null)
		{
			if (cursor.moveToFirst())
			{
				do {
					beanJobs objJob = new beanJobs();

					objJob.setRow_id(Integer.parseInt(cursor.getString(0)));
					objJob.setId(cursor.getString(1));
					objJob.setKm(cursor.getString(2));
					objJob.setMonth(cursor.getString(3));
					objJob.setYear(cursor.getString(4));
					objJob.setComment(cursor.getString(5));
					objJob.setDamge_image(cursor.getString(6));
					objJob.setDamge_image_arr(cursor.getString(7));
					objJob.setIs_ras(cursor.getString(8));
					objJob.setIs_date_requird(cursor.getString(9));
					objJob.setIs_signature_image(cursor.getString(10));
					objJob.setSarvay_date(cursor.getString(11));
					objJob.setDoc_image1(cursor.getString(12));
					objJob.setDoc_image2(cursor.getString(13));
					objJob.setDoc_image3(cursor.getString(14));
					objJob.setDoc_image4(cursor.getString(15));
					objJob.setMission_images(cursor.getString(16));

					arrJobList.add(objJob);
				} while (cursor.moveToNext());
			}
		}

		return arrJobList;
	}

	public int updateSessionJobs(beanJobs objJob) {
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		values.put(KEY_SESSION_EVENT_ID, objJob.getId());
		values.put(KEY_SESSION_KM, objJob.getKm());
		values.put(KEY_SESSION_MONTH, objJob.getMonth());
		values.put(KEY_SESSION_YEAR, objJob.getYear());
		values.put(KEY_SESSION_COMMENT, objJob.getComment());
		values.put(KEY_SESSION_DMAGE_IMAGE, objJob.getDamge_image());
		values.put(KEY_SESSION_DMAGE_IMAGE_arr, objJob.getDamge_image_arr());
		values.put(KEY_SESSION_IS_RAS, objJob.getIs_ras());
		values.put(KEY_SESSION_DATE_REQUIRD, objJob.getIs_date_requird());
		values.put(KEY_SESSION_SIGNATURE_IMAGE, objJob.getIs_signature_image());
		values.put(KEY_SESSION_SAEVAY_DATE, objJob.getSarvay_date());
		values.put(KEY_SESSION_DOC1_IMAGE, objJob.getDoc_image1());
		values.put(KEY_SESSION_DOC2_IMAGE, objJob.getDoc_image2());
		values.put(KEY_SESSION_DOC3_IMAGE, objJob.getDoc_image3());
		values.put(KEY_SESSION_DOC4_IMAGE, objJob.getDoc_image4());
		values.put(KEY_SESSION_MISSION_IMAGE, objJob.getMission_images());

	// updating row
		return db.update(TABLE_STEP3_SESSION, values, KEY_SESSION_EVENT_ID + " = ?",
				new String[] { String.valueOf(objJob.getId()) });
	}



	public void deleteJobSession(beanJobs contact) {
		SQLiteDatabase db = this.getWritableDatabase();
		db.delete(TABLE_STEP3_SESSION, KEY_SESSION_EVENT_ID + " = ?",
				new String[] { String.valueOf(contact.getId()) });
		db.close();
	}



}
