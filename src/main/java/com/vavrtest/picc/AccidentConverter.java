package com.vavrtest.picc;

public class AccidentConverter extends BaseConvert {

    /**
     * @param uwModelPAReq
     * @param uwInsuredPo
     * @param uwAgentPo
     * @return {@link UwPAModelParam}
     */
    public UwPAModelParam convert(UwModelPAReq uwModelPAReq, UwPAInsuredPo uwInsuredPo, UwPAAgentPo uwAgentPo) {
        UwPAModelParam uwPAModelParam = new UwPAModelParam();

        //处理原始字段
        uwPAModelParam.settOrgPa(uwModelPAReq.gettOrg());
        uwPAModelParam.setfOrgPa(uwModelPAReq.getfOrg());
        uwPAModelParam.setIfDiseasePa(uwModelPAReq.getIfDisease());
        uwPAModelParam.setIfMultUwPa(uwModelPAReq.getIfMultUw());
        uwPAModelParam.setIfCiClaimHstPa(uwModelPAReq.getIfCiClaimHst());
        uwPAModelParam.setIfDisabilityHstPa(uwModelPAReq.getIfDisabilityHst());
        uwPAModelParam.setRiskScorePa(uwModelPAReq.getRiskScore());

        //处理被保人衍生字段
        uwPAModelParam.setInsuredVolDeclineAllPa(uwInsuredPo.getInsuredVolDeclineAllPa() != null ? uwInsuredPo.getInsuredVolDeclineAllPa() : 0);
        uwPAModelParam.setInsuredVolUnstdAllPa(uwInsuredPo.getInsuredVolUnstdAllPa() != null ? uwInsuredPo.getInsuredVolUnstdAllPa() : 0);
        uwPAModelParam.setInsuredVolClaimNotAnnPa(uwInsuredPo.getInsuredVolClaimNotAnnPa() != null ? uwInsuredPo.getInsuredVolClaimNotAnnPa() : 0);
        uwPAModelParam.setInsuredVolDecclaimNotAnnPa(uwInsuredPo.getInsuredVolDecclaimNotAnnPa() != null ? uwInsuredPo.getInsuredVolDecclaimNotAnnPa() : 0);
        uwPAModelParam.setInsuredVolUnnormNotAnnPa(uwInsuredPo.getInsuredVolUnnormNotAnnPa() != null ? uwInsuredPo.getInsuredVolUnnormNotAnnPa() : 0);
        uwPAModelParam.setInsuredMedexamDeclineCntPa(uwInsuredPo.getInsuredMedexamDeclineCntPa() != null ? uwInsuredPo.getInsuredMedexamDeclineCntPa() : 0);
        uwPAModelParam.setInsuredMedexamUnstdCntPa(uwInsuredPo.getInsuredMedexamUnstdCntPa() != null ? uwInsuredPo.getInsuredMedexamUnstdCntPa() : 0);
    
        //处理代理人衍生字段
        uwPAModelParam.setAgentVolDeclineCiRatePa(uwAgentPo.getAgentVolDeclineCiRatePa() != null ? uwAgentPo.getAgentVolDeclineCiRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDeclineMedRatePa(uwAgentPo.getAgentVolDeclineMedRatePa() != null ? uwAgentPo.getAgentVolDeclineMedRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDeclineLifeRatePa(uwAgentPo.getAgentVolDeclineLifeRatePa() != null ? uwAgentPo.getAgentVolDeclineLifeRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDeclinePaRatePa(uwAgentPo.getAgentVolDeclinePaRatePa() != null ? uwAgentPo.getAgentVolDeclinePaRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDeclineAllRatePa(uwAgentPo.getAgentVolDeclineAllRatePa() != null ? uwAgentPo.getAgentVolDeclineAllRatePa() : 0.0D);
        uwPAModelParam.setAgentVolCancelCiRatePa(uwAgentPo.getAgentVolCancelCiRatePa() != null ? uwAgentPo.getAgentVolCancelCiRatePa() : 0.0D);
        uwPAModelParam.setAgentVolCancelMedRatePa(uwAgentPo.getAgentVolCancelMedRatePa() != null ? uwAgentPo.getAgentVolCancelMedRatePa() : 0.0D);
        uwPAModelParam.setAgentVolCancelLifeRatePa(uwAgentPo.getAgentVolCancelLifeRatePa() != null ? uwAgentPo.getAgentVolCancelLifeRatePa() : 0.0D);
        uwPAModelParam.setAgentVolCancelPaRatePa(uwAgentPo.getAgentVolCancelPaRatePa() != null ? uwAgentPo.getAgentVolCancelPaRatePa() : 0.0D);
        uwPAModelParam.setAgentVolCancelAllRatePa(uwAgentPo.getAgentVolCancelAllRatePa() != null ? uwAgentPo.getAgentVolCancelAllRatePa() : 0.0D);
        uwPAModelParam.setAgentVol12mClaimMedRatePa(uwAgentPo.getAgentVol12mClaimMedRatePa() != null ? uwAgentPo.getAgentVol12mClaimMedRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDecclaimCiRatePa(uwAgentPo.getAgentVolDecclaimCiRatePa() != null ? uwAgentPo.getAgentVolDecclaimCiRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDecclaimMedRatePa(uwAgentPo.getAgentVolDecclaimMedRatePa() != null ? uwAgentPo.getAgentVolDecclaimMedRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDecclaimLifeRatePa(uwAgentPo.getAgentVolDecclaimLifeRatePa() != null ? uwAgentPo.getAgentVolDecclaimLifeRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDecclaimPaRatePa(uwAgentPo.getAgentVolDecclaimPaRatePa() != null ? uwAgentPo.getAgentVolDecclaimPaRatePa() : 0.0D);
        uwPAModelParam.setAgentVolDecclaimNotAnnRatePa(uwAgentPo.getAgentVolDecclaimNotAnnRatePa() != null ? uwAgentPo.getAgentVolDecclaimNotAnnRatePa() : 0.0D);
        uwPAModelParam.setAgentClmInsuredToHospitalPa(uwAgentPo.getAgentClmInsuredToHospitalPa() != null ? uwAgentPo.getAgentClmInsuredToHospitalPa() : 0.0D);
        uwPAModelParam.setAgentClmInsuredToDiseasePa(uwAgentPo.getAgentClmInsuredToDiseasePa() != null ? uwAgentPo.getAgentClmInsuredToDiseasePa() : 0.0D);
        uwPAModelParam.setAgentClmInsuredToHospitalAndDiseasePa(uwAgentPo.getAgentClmInsuredToHospitalAndDiseasePa() != null ? uwAgentPo.getAgentClmInsuredToHospitalAndDiseasePa() : 0.0D);


        return uwPAModelParam;
    }


    @Override
    public ModelTypeEnum getModelType() {
        return ModelTypeEnum.PA;
    }
}

