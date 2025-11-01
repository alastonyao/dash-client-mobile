package com.mobin.mobil.leaderparebrise.adapters;

import android.graphics.Color;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leaderparebrise.R;
import com.mobin.mobil.leaderparebrise.controllers.JobDetailActivity;
import com.mobin.mobil.leaderparebrise.model.beanJobs;
import com.mobin.mobil.leaderparebrise.utils.SLeekUI;

import java.util.List;

/**
 * Created by macbook on 23/11/2017.
 */

public class JobsAdapter extends BaseRecyclerAdaper {

    private List<beanJobs> list;

    public JobsAdapter(List<beanJobs> list) {
        this.list = list;
    }

    @Override
    public GeneralViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        GeneralViewHolder holder = new GeneralViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_jobs_new, parent, false), listener, GeneralViewHolder.AdapterType.jobs);
        holder.setList(list);
        return holder;
    }

    @Override
    public void onBindViewHolder(GeneralViewHolder holder, int position) {
        beanJobs plumberJobs = list.get(position);
        //Contact contact = plumberJobs.getContact();
        try {
            holder.jobCreatedAt.setText(SLeekUI.formattedFrenchDate(plumberJobs.getStart_date()));
            holder.jobEndedAt.setText(SLeekUI.formattedFrenchDate(plumberJobs.getEnd_date()));

            holder.textMarque.setText(plumberJobs.getMarque());
            holder.textModel.setText(plumberJobs.getModele());
            holder.textImmatriculation.setText(plumberJobs.getImmatriculation());

            String strVitrageName=plumberJobs.getVitrage_name().trim();
            strVitrageName=strVitrageName.replace("|","\n");
            holder.textPièces.setText(strVitrageName);

            String strLogType=plumberJobs.getLog_type();
            String FinalLogType="";
            if(strLogType.equals("meeting"))
            {
                FinalLogType="Intervention";

            }else if(strLogType.equals("garantie"))
            {
                FinalLogType="SAV";//Garantie
            }else if(strLogType.equals("mission"))
            {
                FinalLogType="Missions";//Récupération pièces
            }else if(strLogType.equals("call"))
            {
                FinalLogType="Appel/Rappel";
            }

            holder.tvLogType.setText(FinalLogType);

            if(strLogType.equalsIgnoreCase("meeting")) //meeting=Intervention
            {

                String strCity=plumberJobs.getCity().trim();
                if(!strCity.equalsIgnoreCase("") && strCity !=null)
                {
                    strCity=strCity.toUpperCase();
                }else
                {
                    strCity="";
                }
                holder.textAddress.setText(plumberJobs.getPostal_code().trim()+", "+strCity);
                //holder.textAddress.setText(plumberJobs.getAdresse_intervention().trim());

                holder.header.setVisibility(View.VISIBLE);
                holder.line.setVisibility(View.VISIBLE);
                holder.linDisc.setVisibility(View.VISIBLE);

                int currentStpe= Integer.parseInt(plumberJobs.getCurrent_steps());
                if(currentStpe == 0)
                {
                    holder.tvStatus.setText("En attente");
                    holder.tvStatus.setTextColor(Color.WHITE);
                    holder.tvStatus.setBackgroundColor(Color.parseColor("#008000"));
                }else if(currentStpe >0 && currentStpe < 4)
                {
                    holder.tvStatus.setText("En cours");
                    holder.tvStatus.setTextColor(Color.WHITE);
                    holder.tvStatus.setBackgroundColor(Color.RED);
                }else if(currentStpe >=4)
                {
                    holder.tvStatus.setText("Terminée");//
                    holder.tvStatus.setTextColor(Color.WHITE);
                    holder.tvStatus.setBackgroundColor(Color.parseColor("#0000FF"));
                }

                String Doc1=plumberJobs.getGreen_card();
                String Doc2=plumberJobs.getGray_card();
                String Doc3=plumberJobs.getAnother_document();
                String Doc4=plumberJobs.getGet_check();
                String DocValue4= plumberJobs.getGet_check_value();
                String Doc5=plumberJobs.getInsurance_number();

                if(Doc1.equalsIgnoreCase("1") || Doc2.equalsIgnoreCase("1") || Doc3.equalsIgnoreCase("1") || Doc4.equalsIgnoreCase("1") || Doc5.equalsIgnoreCase("1"))
                {
                    holder.linVerificationSteps.setVisibility(View.VISIBLE);

                    String strVerificationSteps="";

                    if(Doc1.equalsIgnoreCase("1"))
                    {
                        strVerificationSteps="Doit récupérer Carte verte";
                    }

                    if(Doc2.equalsIgnoreCase("1"))
                    {
                        if(!strVerificationSteps.equalsIgnoreCase(""))
                        {
                            strVerificationSteps=strVerificationSteps+"\nDoit récupérer Carte grise";
                        }else
                        {
                            strVerificationSteps="Doit récupérer Carte grise";
                        }

                    }

                    if(Doc3.equalsIgnoreCase("1"))
                    {
                        if(!strVerificationSteps.equalsIgnoreCase(""))
                        {
                            strVerificationSteps=strVerificationSteps+"\nDoit récupérer un autre document";
                        }else
                        {
                            strVerificationSteps="Doit récupérer un autre document";
                        }

                    }

                    if(Doc4.equalsIgnoreCase("1"))
                    {
                        if(!strVerificationSteps.equalsIgnoreCase(""))
                        {
                            strVerificationSteps=strVerificationSteps+"\nDoit récupérer un Paiement "+DocValue4+"€";
                        }else
                        {
                            strVerificationSteps="Doit récupérer un Paiement "+DocValue4+"€";
                        }
                    }

                    if(Doc5.equalsIgnoreCase("1"))
                    {
                        if(!strVerificationSteps.equalsIgnoreCase(""))
                        {
                            strVerificationSteps=strVerificationSteps+"\nDoit appeller assurance";
                        }else
                        {
                            strVerificationSteps="Doit appeller assurance";
                        }

                    }



                    holder.textVerificationSteps.setText(""+strVerificationSteps);

                    if(Doc4.equalsIgnoreCase("1"))
                    {
                        //holder.linAmount.setVisibility(View.VISIBLE);
                        //holder.textAmount.setText("€"+DocValue4);
                    }else
                    {
                        //holder.linAmount.setVisibility(View.GONE);
                    }


                }else
                {
                    holder.linVerificationSteps.setVisibility(View.GONE);
                    //holder.linAmount.setVisibility(View.GONE);
                }

            }else
            {
                holder.textAddress.setText(plumberJobs.getSchedule_title().trim());
                holder.header.setVisibility(View.GONE);
                holder.line.setVisibility(View.GONE);
                holder.linDisc.setVisibility(View.GONE);
                holder.linVerificationSteps.setVisibility(View.GONE);

                int currentStpe= Integer.parseInt(plumberJobs.getCurrent_steps());
                if(currentStpe == 0 )
                {
                    holder.tvStatus.setText("En attente");
                    holder.tvStatus.setTextColor(Color.WHITE);
                    holder.tvStatus.setBackgroundColor(Color.parseColor("#008000"));
                }else if(currentStpe == 1)
                {
                    holder.tvStatus.setText("En cours");//
                    holder.tvStatus.setTextColor(Color.WHITE);
                    holder.tvStatus.setBackgroundColor(Color.RED);
                }else
                {
                    holder.tvStatus.setText("Terminée");//
                    holder.tvStatus.setTextColor(Color.WHITE);
                    holder.tvStatus.setBackgroundColor(Color.parseColor("#0000FF"));
                }

            }



            String strLastname="";
            if(plumberJobs.getLast_name() != null && ! plumberJobs.getLast_name().equalsIgnoreCase(""))
            {
                strLastname=plumberJobs.getLast_name().trim();
            }else
            {
                strLastname="";
            }

            String strFirstname="";
            if(plumberJobs.getFirst_name() != null && !plumberJobs.getFirst_name().equalsIgnoreCase(""))
            {
                strFirstname=plumberJobs.getFirst_name().trim();
                StringBuilder builder = new StringBuilder();
                String cap = strFirstname.substring(0, 1).toUpperCase() + strFirstname.substring(1).toLowerCase();
                builder.append(cap);
                strFirstname=builder.toString();
            }else
            {
                strFirstname="";
            }

            String strCompanyName="";
            if(plumberJobs.getCompany() !=null && !plumberJobs.getCompany().equalsIgnoreCase(""))
            {
                strCompanyName=plumberJobs.getCompany();
            }else
            {
                strCompanyName="";
            }


            if(!strCompanyName.equalsIgnoreCase(""))
            {
                holder.customerName.setText(Html.fromHtml("<B>Soc "+strCompanyName+" <big> "+ strLastname.toUpperCase()+"</big></B> <big>"+strFirstname+"</big>"));
            }else
            {
                if(plumberJobs.getGender().equalsIgnoreCase("Soc"))
                {
                    holder.customerName.setText(Html.fromHtml("<B> <big>"+strLastname.toUpperCase()+"</big></B> <big>"+strFirstname +"</big>"));
                }else
                {
                    holder.customerName.setText(Html.fromHtml("<B> <big>"+plumberJobs.getGender()+" "+strLastname.toUpperCase()+"</big></B> <big>"+strFirstname +"</big>"));
                }

            }


//            if(!strLastname.equalsIgnoreCase("") && !strFirstname.equalsIgnoreCase(""))
//            {
//
//                holder.customerName.setText(strLastname.toUpperCase() + " " + strFirstname);
//
//                if (strCompanyName == null && strCompanyName.equalsIgnoreCase(""))
//                {
//                    holder.textCompanyName.setVisibility(View.GONE);
//                } else {
//                    holder.textCompanyName.setText("Soc " + plumberJobs.getCompany());
//                    holder.textCompanyName.setVisibility(View.VISIBLE);
//                }
//            }

        }catch (Exception e)
        {

        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }


}
