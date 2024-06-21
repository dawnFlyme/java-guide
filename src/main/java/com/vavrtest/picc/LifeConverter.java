package com.vavrtest.picc;

public class LifeConverter extends BaseConvert {

    /**
     * @param uwModelLifeReq
     * @param uwInsuredPo
     * @param uwAgentPo
     * @return {@link UwLifeModelParam}
     */
    public UwLifeModelParam convert(UwModelLifeReq uwModelLifeReq, UwLifeInsuredPo uwInsuredPo, UwLifeAgentPo uwAgentPo) {
        UwLifeModelParam uwLifeModelParam = new UwLifeModelParam();

        //处理原始字段
        uwLifeModelParam.settOrgLife(uwModelLifeReq.gettOrg());
        uwLifeModelParam.setfOrgLife(uwModelLifeReq.getfOrg());
        uwLifeModelParam.setIfDiseaseLife(uwModelLifeReq.getIfDisease());
        uwLifeModelParam.setIfFamilyHstLife(uwModelLifeReq.getIfFamilyHst());
        uwLifeModelParam.setIfClaimDenialLife(uwModelLifeReq.getIfClaimDenial());
        uwLifeModelParam.setPremiumInstallmentLife(uwModelLifeReq.getPremiumInstallment());
        uwLifeModelParam.setInsuredAmtLife(uwModelLifeReq.getInsuredAmt());
        uwLifeModelParam.setRiskScoreLife(uwModelLifeReq.getRiskScore());

        //处理被保人衍生字段
        uwLifeModelParam.setInsuredVolDeclineAllLife(uwInsuredPo.getInsuredVolDeclineAllLife() != null ? uwInsuredPo.getInsuredVolDeclineAllLife() : 0);
        uwLifeModelParam.setInsuredVolSurrenderAnnLife(uwInsuredPo.getInsuredVolSurrenderAnnLife() != null ? uwInsuredPo.getInsuredVolSurrenderAnnLife() : 0);
        uwLifeModelParam.setInsuredVolClaimNotAnnLife(uwInsuredPo.getInsuredVolClaimNotAnnLife() != null ? uwInsuredPo.getInsuredVolClaimNotAnnLife() : 0);
        uwLifeModelParam.setInsuredVolDecclaimNotAnnLife(uwInsuredPo.getInsuredVolDecclaimNotAnnLife() != null ? uwInsuredPo.getInsuredVolDecclaimNotAnnLife() : 0);
        uwLifeModelParam.setInsuredAsHolderVolClmAllLife(uwInsuredPo.getInsuredAsHolderVolClmAllLife() != null ? uwInsuredPo.getInsuredAsHolderVolClmAllLife() : 0);
        uwLifeModelParam.setInsuredAsHolderVolDecclmAllLife(uwInsuredPo.getInsuredAsHolderVolDecclmAllLife() != null ? uwInsuredPo.getInsuredAsHolderVolDecclmAllLife() : 0);

        //处理代理人衍生字段
        uwLifeModelParam.setAgentVolDeclineCiRateLife(uwAgentPo.getAgentVolDeclineCiRateLife() != null ? uwAgentPo.getAgentVolDeclineCiRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolDeclineMedRateLife(uwAgentPo.getAgentVolDeclineMedRateLife() != null ? uwAgentPo.getAgentVolDeclineMedRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolDeclineLifeRateLife(uwAgentPo.getAgentVolDeclineLifeRateLife() != null ? uwAgentPo.getAgentVolDeclineLifeRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolDeclineRateLife(uwAgentPo.getAgentVolDeclineRateLife() != null ? uwAgentPo.getAgentVolDeclineRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolCancelCiRateLife(uwAgentPo.getAgentVolCancelCiRateLife() != null ? uwAgentPo.getAgentVolCancelCiRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol12mClaimMedRateLife(uwAgentPo.getAgentVol12mClaimMedRateLife() != null ? uwAgentPo.getAgentVol12mClaimMedRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol12mClaimLifeRateLife(uwAgentPo.getAgentVol12mClaimLifeRateLife() != null ? uwAgentPo.getAgentVol12mClaimLifeRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol12mClaimNotAnnRateLife(uwAgentPo.getAgentVol12mClaimNotAnnRateLife() != null ? uwAgentPo.getAgentVol12mClaimNotAnnRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol24mClaimCiRateLife(uwAgentPo.getAgentVol24mClaimCiRateLife() != null ? uwAgentPo.getAgentVol24mClaimCiRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol24mClaimMedRateLife(uwAgentPo.getAgentVol24mClaimMedRateLife() != null ? uwAgentPo.getAgentVol24mClaimMedRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol24mClaimLifeRateLife(uwAgentPo.getAgentVol24mClaimLifeRateLife() != null ? uwAgentPo.getAgentVol24mClaimLifeRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol24mClaimNotAnnRateLife(uwAgentPo.getAgentVol24mClaimNotAnnRateLife() != null ? uwAgentPo.getAgentVol24mClaimNotAnnRateLife() : 0.0D);
        uwLifeModelParam.setAgentVol36mClaimMedRateLife(uwAgentPo.getAgentVol36mClaimMedRateLife() != null ? uwAgentPo.getAgentVol36mClaimMedRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolDecclaimMedRateLife(uwAgentPo.getAgentVolDecclaimMedRateLife() != null ? uwAgentPo.getAgentVolDecclaimMedRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolDecclaimLifeRateLife(uwAgentPo.getAgentVolDecclaimLifeRateLife() != null ? uwAgentPo.getAgentVolDecclaimLifeRateLife() : 0.0D);
        uwLifeModelParam.setAgentVolDecclaimNotAnnRateLife(uwAgentPo.getAgentVolDecclaimNotAnnRateLife() != null ? uwAgentPo.getAgentVolDecclaimNotAnnRateLife() : 0.0D);
        uwLifeModelParam.setAgentInsuredAddCiPolRateLife(uwAgentPo.getAgentInsuredAddCiPolRateLife() != null ? uwAgentPo.getAgentInsuredAddCiPolRateLife() : 0.0D);
        uwLifeModelParam.setAgentInsuredAddMedPolRateLife(uwAgentPo.getAgentInsuredAddMedPolRateLife() != null ? uwAgentPo.getAgentInsuredAddMedPolRateLife() : 0.0D);
        uwLifeModelParam.setAgentInsuredAddLiifePolRateLife(uwAgentPo.getAgentInsuredAddLiifePolRateLife() != null ? uwAgentPo.getAgentInsuredAddLiifePolRateLife() : 0.0D);
        uwLifeModelParam.setAgentInsuredAddPolRateLife(uwAgentPo.getAgentInsuredAddPolRateLife() != null ? uwAgentPo.getAgentInsuredAddPolRateLife() : 0.0D);
        uwLifeModelParam.setAgentClmInsuredToHospitalLife(uwAgentPo.getAgentClmInsuredToHospitalLife() != null ? uwAgentPo.getAgentClmInsuredToHospitalLife() : 0.0D);
        uwLifeModelParam.setAgentClmInsuredToDiseaseLife(uwAgentPo.getAgentClmInsuredToDiseaseLife() != null ? uwAgentPo.getAgentClmInsuredToDiseaseLife() : 0.0D);
        uwLifeModelParam.setAgentClmInsuredToHospitalAndDiseaseLife(uwAgentPo.getAgentClmInsuredToHospitalAndDiseaseLife() != null ? uwAgentPo.getAgentClmInsuredToHospitalAndDiseaseLife() : 0.0D);

        return uwLifeModelParam;
    }


    @Override
    public ModelTypeEnum getModelType() {
        return ModelTypeEnum.LIFE;
    }
}

