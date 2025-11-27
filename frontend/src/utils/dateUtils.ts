import { format, differenceInDays, addYears, isBefore } from 'date-fns';

export const formatDate = (dateString: string): string => {
  return format(new Date(dateString), 'dd MMMM yyyy');
};

export const getNextBirthday = (birthDate: string): Date => {
  const today = new Date();
  const birth = new Date(birthDate);
  const thisYearBirthday = new Date(today.getFullYear(), birth.getMonth(), birth.getDate());
  
  if (isBefore(thisYearBirthday, today) || thisYearBirthday.getTime() === today.getTime()) {
    return addYears(thisYearBirthday, 1);
  }
  
  return thisYearBirthday;
};

export const getDaysUntilBirthday = (birthDate: string): number => {
  const nextBirthday = getNextBirthday(birthDate);
  return differenceInDays(nextBirthday, new Date());
};

export const getAge = (birthDate: string): number => {
  const today = new Date();
  const birth = new Date(birthDate);
  let age = today.getFullYear() - birth.getFullYear();
  const monthDiff = today.getMonth() - birth.getMonth();
  
  if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birth.getDate())) {
    age--;
  }
  
  return age;
};

