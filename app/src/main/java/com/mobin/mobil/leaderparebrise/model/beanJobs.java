package com.mobin.mobil.leaderparebrise.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

/**
 * Created by macbook on 23/11/2017.
 */

public class beanJobs
{
    int row_id;
    String id,user_id,type,message,log_type,start_date,end_date,event_type,technician_id,current_steps,is_other_event_work,is_technician_work,vitrage_name;
    String schedule_title,lat,lng,dossier_id,adresse_intervention;
    String first_name,last_name,company,email,phone,street_1,city,state,country;
    String immatriculation,marque,modele;
    String id_intervention,green_card,gray_card,another_document,another_document_value,get_check,get_check_value,check_desc,insurance_number,insurance_number_value;
    String pdf_name,pdf_url;
    String is_updatable,step1,step2,step3,step4,step5;
    String km,month,year,comment,damge_image,damge_image_arr,is_ras,is_date_requird,is_signature_image,doc_image1,doc_image2,doc_image3,doc_image4;
    String Sarvay_date,filterbyDate,last_step_comment,last_step_image,gender,postal_code,assurance_desc;
    String mission_images;
    String steps1_times,steps2_times,steps3_times,steps4_times,steps4_rate,steps4_reviews;

    public beanJobs()
    {

    }


    public beanJobs(String id, String user_id, String type, String message, String log_type, String start_date, String end_date, String event_type, String technician_id,
                    String current_steps, String is_other_event_work, String is_technician_work, String vitrage_name,
                    String schedule_title, String lat, String lng, String dossier_id, String adresse_intervention,
                    String first_name, String last_name, String company, String email, String phone, String street_1, String city, String state, String country,
                    String immatriculation, String marque, String modele, String id_intervention, String green_card, String gray_card, String another_document, String another_document_value,
                    String get_check, String get_check_value, String check_desc, String insurance_number, String insurance_number_value, String pdf_name, String pdf_url,
                    String is_updatable, String step1, String step2, String step3, String step4, String step5, String km, String month, String year,
                    String comment, String damge_image, String damge_image_arr, String is_ras, String is_date_requird, String is_signature_image, String doc_image1, String doc_image2,
                    String doc_image3, String doc_image4, String Sarvay_date, String filterbyDate, String last_step_comment, String last_step_image, String gender,
                    String postal_code,String assurance_desc,String mission_images,String steps1_times,String steps2_times,String steps3_times,String steps4_times,String steps4_rate,String steps4_reviews)
    {

        this.id = id;
        this.user_id = user_id;
        this.type = type;
        this.message = message;
        this.log_type = log_type;
        this.start_date = start_date;
        this.end_date = end_date;
        this.event_type = event_type;
        this.technician_id = technician_id;
        this.current_steps=current_steps;
        this.is_other_event_work=is_other_event_work;
        this.is_technician_work=is_technician_work;
        this.vitrage_name=vitrage_name;
        this.schedule_title=schedule_title;
        this.lat=lat;
        this.lng=lng;
        this.dossier_id=dossier_id;
        this.adresse_intervention=adresse_intervention;
        this.first_name=first_name;
        this.last_name=last_name;
        this.company=company;
        this.email=email;
        this.phone=phone;
        this.street_1=street_1;
        this.city=city;
        this.state=state;
        this.country=country;
        this.immatriculation=immatriculation;
        this.marque=marque;
        this.modele=modele;
        this.id_intervention=id_intervention;
        this.green_card=green_card;
        this.gray_card=gray_card;
        this.another_document=another_document;
        this.another_document_value=another_document_value;
        this.get_check=get_check;
        this.get_check_value=get_check_value;
        this.check_desc=check_desc;
        this.insurance_number=insurance_number;
        this.insurance_number_value=insurance_number_value;
        this.pdf_name=pdf_name;
        this.pdf_url=pdf_url;
        this.is_updatable=is_updatable;
        this.step1=step1;
        this.step2=step2;
        this.step3=step3;
        this.step4=step4;
        this.step5=step5;
        this.km=km;
        this.month=month;
        this.year=year;
        this.comment=comment;
        this.damge_image=damge_image;
        this.damge_image_arr=damge_image_arr;
        this.is_ras=is_ras;
        this.is_date_requird=is_date_requird;
        this.is_signature_image=is_signature_image;
        this.doc_image1=doc_image1;
        this.doc_image2=doc_image2;
        this.doc_image3=doc_image3;
        this.doc_image4=doc_image4;
        this.Sarvay_date=Sarvay_date;
        this.filterbyDate=filterbyDate;
        this.last_step_comment=last_step_comment;
        this.last_step_image=last_step_image;
        this.gender=gender;
        this.postal_code=postal_code;
        this.assurance_desc=assurance_desc;
        this.mission_images=mission_images;
        this.steps1_times=steps1_times;
        this.steps2_times=steps2_times;
        this.steps3_times=steps3_times;
        this.steps4_times=steps4_times;
        this.steps4_rate=steps4_rate;
        this.steps4_reviews=steps4_reviews;

    }


    public beanJobs(int row_id, String id, String user_id, String type, String message, String log_type, String start_date, String end_date, String event_type, String technician_id,
                    String current_steps, String is_other_event_work, String is_technician_work, String vitrage_name,
                    String schedule_title, String lat, String lng, String dossier_id, String adresse_intervention,
                    String first_name, String last_name, String company, String email, String phone, String street_1, String city, String state, String country,
                    String immatriculation, String marque, String modele, String id_intervention, String green_card, String gray_card, String another_document, String another_document_value,
                    String get_check, String get_check_value, String check_desc, String insurance_number, String insurance_number_value, String pdf_name, String pdf_url,
                    String is_updatable, String step1, String step2, String step3, String step4, String step5, String km, String month, String year,
                    String comment, String damge_image, String damge_image_arr, String is_ras, String is_date_requird, String is_signature_image, String doc_image1, String doc_image2,
                    String doc_image3, String doc_image4, String Sarvay_date, String filterbyDate, String last_step_comment, String last_step_image, String gender,
                    String postal_code, String assurance_desc, String mission_images, String steps1_times, String steps2_times, String steps3_times, String steps4_times, String steps4_rate, String steps4_reviews)
    {
        this.row_id =row_id;
        this.id = id;
        this.user_id = user_id;
        this.type = type;
        this.message = message;
        this.log_type = log_type;
        this.start_date = start_date;
        this.end_date = end_date;
        this.event_type = event_type;
        this.technician_id = technician_id;
        this.current_steps=current_steps;
        this.is_other_event_work=is_other_event_work;
        this.is_technician_work=is_technician_work;
        this.vitrage_name=vitrage_name;
        this.schedule_title=schedule_title;
        this.lat=lat;
        this.lng=lng;
        this.dossier_id=dossier_id;
        this.adresse_intervention=adresse_intervention;
        this.first_name=first_name;
        this.last_name=last_name;
        this.company=company;
        this.email=email;
        this.phone=phone;
        this.street_1=street_1;
        this.city=city;
        this.state=state;
        this.country=country;
        this.immatriculation=immatriculation;
        this.marque=marque;
        this.modele=modele;
        this.id_intervention=id_intervention;
        this.green_card=green_card;
        this.gray_card=gray_card;
        this.another_document=another_document;
        this.another_document_value=another_document_value;
        this.get_check=get_check;
        this.get_check_value=get_check_value;
        this.check_desc=check_desc;
        this.insurance_number=insurance_number;
        this.insurance_number_value=insurance_number_value;
        this.pdf_name=pdf_name;
        this.pdf_url=pdf_url;
        this.is_updatable=is_updatable;
        this.step1=step1;
        this.step2=step2;
        this.step3=step3;
        this.step4=step4;
        this.step5=step5;
        this.km=km;
        this.month=month;
        this.year=year;
        this.comment=comment;
        this.damge_image=damge_image;
        this.damge_image_arr=damge_image_arr;
        this.is_ras=is_ras;
        this.is_date_requird=is_date_requird;
        this.is_signature_image=is_signature_image;
        this.doc_image1=doc_image1;
        this.doc_image2=doc_image2;
        this.doc_image3=doc_image3;
        this.doc_image4=doc_image4;
        this.Sarvay_date=Sarvay_date;
        this.filterbyDate=filterbyDate;
        this.last_step_comment=last_step_comment;
        this.last_step_image=last_step_image;
        this.gender=gender;
        this.postal_code=postal_code;
        this.assurance_desc=assurance_desc;
        this.mission_images=mission_images;
        this.steps1_times=steps1_times;
        this.steps2_times=steps2_times;
        this.steps3_times=steps3_times;
        this.steps4_times=steps4_times;
        this.steps4_rate=steps4_rate;
        this.steps4_reviews=steps4_reviews;
    }


    public beanJobs(int row_id,String id,String km, String month, String year,String comment, String damge_image, String damge_image_arr,
                    String is_ras, String is_date_requird, String is_signature_image,String Sarvay_date, String doc_image1, String doc_image2,
                    String doc_image3, String doc_image4,String mission_images)
    {
        this.row_id=row_id;
        this.id = id;
        this.km=km;
        this.month=month;
        this.year=year;
        this.comment=comment;
        this.damge_image=damge_image;
        this.damge_image_arr=damge_image_arr;
        this.is_ras=is_ras;
        this.is_date_requird=is_date_requird;
        this.is_signature_image=is_signature_image;
        this.Sarvay_date=Sarvay_date;
        this.doc_image1=doc_image1;
        this.doc_image2=doc_image2;
        this.doc_image3=doc_image3;
        this.doc_image4=doc_image4;
        this.mission_images=mission_images;
    }

    public beanJobs(String id,String km, String month, String year,String comment, String damge_image, String damge_image_arr,
                    String is_ras, String is_date_requird, String is_signature_image,String Sarvay_date, String doc_image1, String doc_image2,
                    String doc_image3, String doc_image4,String mission_images)
    {
        this.id = id;
        this.km=km;
        this.month=month;
        this.year=year;
        this.comment=comment;
        this.damge_image=damge_image;
        this.damge_image_arr=damge_image_arr;
        this.is_ras=is_ras;
        this.is_date_requird=is_date_requird;
        this.is_signature_image=is_signature_image;
        this.Sarvay_date=Sarvay_date;
        this.doc_image1=doc_image1;
        this.doc_image2=doc_image2;
        this.doc_image3=doc_image3;
        this.doc_image4=doc_image4;
        this.mission_images=mission_images;
    }



    public int getRow_id() {
        return row_id;
    }

    public void setRow_id(int row_id) {
        this.row_id = row_id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLog_type() {
        return log_type;
    }

    public void setLog_type(String log_type) {
        this.log_type = log_type;
    }

    public String getStart_date() {
        return start_date;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }

    public String getEvent_type() {
        return event_type;
    }

    public void setEvent_type(String event_type) {
        this.event_type = event_type;
    }

    public String getTechnician_id() {
        return technician_id;
    }

    public void setTechnician_id(String technician_id) {
        this.technician_id = technician_id;
    }

    public String getCurrent_steps() {
        return current_steps;
    }

    public void setCurrent_steps(String current_steps) {
        this.current_steps = current_steps;
    }

    public String getIs_other_event_work() {
        return is_other_event_work;
    }

    public void setIs_other_event_work(String is_other_event_work) {
        this.is_other_event_work = is_other_event_work;
    }

    public String getIs_technician_work() {
        return is_technician_work;
    }

    public void setIs_technician_work(String is_technician_work) {
        this.is_technician_work = is_technician_work;
    }

    public String getVitrage_name() {
        return vitrage_name;
    }

    public void setVitrage_name(String vitrage_name) {
        this.vitrage_name = vitrage_name;
    }

    public String getSchedule_title() {
        return schedule_title;
    }

    public void setSchedule_title(String schedule_title) {
        this.schedule_title = schedule_title;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLng() {
        return lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getDossier_id() {
        return dossier_id;
    }

    public void setDossier_id(String dossier_id) {
        this.dossier_id = dossier_id;
    }

    public String getAdresse_intervention() {
        return adresse_intervention;
    }

    public void setAdresse_intervention(String adresse_intervention) {
        this.adresse_intervention = adresse_intervention;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStreet_1() {
        return street_1;
    }

    public void setStreet_1(String street_1) {
        this.street_1 = street_1;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getId_intervention() {
        return id_intervention;
    }

    public void setId_intervention(String id_intervention) {
        this.id_intervention = id_intervention;
    }

    public String getGreen_card() {
        return green_card;
    }

    public void setGreen_card(String green_card) {
        this.green_card = green_card;
    }

    public String getGray_card() {
        return gray_card;
    }

    public void setGray_card(String gray_card) {
        this.gray_card = gray_card;
    }

    public String getAnother_document() {
        return another_document;
    }

    public void setAnother_document(String another_document) {
        this.another_document = another_document;
    }

    public String getAnother_document_value() {
        return another_document_value;
    }

    public void setAnother_document_value(String another_document_value) {
        this.another_document_value = another_document_value;
    }

    public String getGet_check() {
        return get_check;
    }

    public void setGet_check(String get_check) {
        this.get_check = get_check;
    }

    public String getGet_check_value() {
        return get_check_value;
    }

    public void setGet_check_value(String get_check_value) {
        this.get_check_value = get_check_value;
    }

    public String getCheck_desc() {
        return check_desc;
    }

    public void setCheck_desc(String check_desc) {
        this.check_desc = check_desc;
    }

    public String getInsurance_number() {
        return insurance_number;
    }

    public void setInsurance_number(String insurance_number) {
        this.insurance_number = insurance_number;
    }

    public String getInsurance_number_value() {
        return insurance_number_value;
    }

    public void setInsurance_number_value(String insurance_number_value) {
        this.insurance_number_value = insurance_number_value;
    }

    public String getPdf_name() {
        return pdf_name;
    }

    public void setPdf_name(String pdf_name) {
        this.pdf_name = pdf_name;
    }

    public String getPdf_url() {
        return pdf_url;
    }

    public void setPdf_url(String pdf_url) {
        this.pdf_url = pdf_url;
    }

    public String getIs_updatable() {
        return is_updatable;
    }

    public void setIs_updatable(String is_updatable) {
        this.is_updatable = is_updatable;
    }

    public String getStep1() {
        return step1;
    }

    public void setStep1(String step1) {
        this.step1 = step1;
    }

    public String getStep2() {
        return step2;
    }

    public void setStep2(String step2) {
        this.step2 = step2;
    }

    public String getStep3() {
        return step3;
    }

    public void setStep3(String step3) {
        this.step3 = step3;
    }

    public String getStep4() {
        return step4;
    }

    public void setStep4(String step4) {
        this.step4 = step4;
    }

    public String getStep5() {
        return step5;
    }

    public void setStep5(String step5) {
        this.step5 = step5;
    }

    public String getKm() {
        return km;
    }

    public void setKm(String km) {
        this.km = km;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDamge_image() {
        return damge_image;
    }

    public void setDamge_image(String damge_image) {
        this.damge_image = damge_image;
    }

    public String getDamge_image_arr() {
        return damge_image_arr;
    }

    public void setDamge_image_arr(String damge_image_arr) {
        this.damge_image_arr = damge_image_arr;
    }

    public String getIs_ras() {
        return is_ras;
    }

    public void setIs_ras(String is_ras) {
        this.is_ras = is_ras;
    }

    public String getIs_date_requird() {
        return is_date_requird;
    }

    public void setIs_date_requird(String is_date_requird) {
        this.is_date_requird = is_date_requird;
    }

    public String getIs_signature_image() {
        return is_signature_image;
    }

    public void setIs_signature_image(String is_signature_image) {
        this.is_signature_image = is_signature_image;
    }

    public String getDoc_image1() {
        return doc_image1;
    }

    public void setDoc_image1(String doc_image1) {
        this.doc_image1 = doc_image1;
    }

    public String getDoc_image2() {
        return doc_image2;
    }

    public void setDoc_image2(String doc_image2) {
        this.doc_image2 = doc_image2;
    }

    public String getDoc_image3() {
        return doc_image3;
    }

    public void setDoc_image3(String doc_image3) {
        this.doc_image3 = doc_image3;
    }

    public String getDoc_image4() {
        return doc_image4;
    }

    public void setDoc_image4(String doc_image4) {
        this.doc_image4 = doc_image4;
    }

    public String getSarvay_date() {
        return Sarvay_date;
    }

    public void setSarvay_date(String sarvay_date) {
        Sarvay_date = sarvay_date;
    }

    public String getFilterbyDate() {
        return filterbyDate;
    }

    public void setFilterbyDate(String filterbyDate) {
        this.filterbyDate = filterbyDate;
    }

    public String getLast_step_comment() {
        return last_step_comment;
    }

    public void setLast_step_comment(String last_step_comment) {
        this.last_step_comment = last_step_comment;
    }

    public String getLast_step_image() {
        return last_step_image;
    }

    public void setLast_step_image(String last_step_image) {
        this.last_step_image = last_step_image;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPostal_code() {
        return postal_code;
    }

    public void setPostal_code(String postal_code) {
        this.postal_code = postal_code;
    }

    public String getAssurance_desc() {
        return assurance_desc;
    }

    public void setAssurance_desc(String assurance_desc) {
        this.assurance_desc = assurance_desc;
    }

    public String getMission_images() {
        return mission_images;
    }

    public void setMission_images(String mission_images) {
        this.mission_images = mission_images;
    }

    public String getSteps1_times() {
        return steps1_times;
    }

    public void setSteps1_times(String steps1_times) {
        this.steps1_times = steps1_times;
    }

    public String getSteps2_times() {
        return steps2_times;
    }

    public void setSteps2_times(String steps2_times) {
        this.steps2_times = steps2_times;
    }

    public String getSteps3_times() {
        return steps3_times;
    }

    public void setSteps3_times(String steps3_times) {
        this.steps3_times = steps3_times;
    }

    public String getSteps4_times() {
        return steps4_times;
    }

    public void setSteps4_times(String steps4_times) {
        this.steps4_times = steps4_times;
    }

    public String getSteps4_rate() {
        return steps4_rate;
    }

    public void setSteps4_rate(String steps4_rate) {
        this.steps4_rate = steps4_rate;
    }

    public String getSteps4_reviews() {
        return steps4_reviews;
    }

    public void setSteps4_reviews(String steps4_reviews) {
        this.steps4_reviews = steps4_reviews;
    }
}
